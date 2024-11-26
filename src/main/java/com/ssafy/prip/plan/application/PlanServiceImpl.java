package com.ssafy.prip.plan.application;

import com.ssafy.prip.S3.S3Service;
import com.ssafy.prip.auth.application.UserDetailsServiceImpl;
import com.ssafy.prip.place.domain.Place;
import com.ssafy.prip.place.infrastructure.PlaceRepository;
import com.ssafy.prip.plan.PlanNotFoundException;
import com.ssafy.prip.plan.domain.Plan;
import com.ssafy.prip.plan.domain.PlanDetail;
import com.ssafy.prip.plan.dto.PlanCreateRequest;
import com.ssafy.prip.plan.dto.PlanDetailDto;
import com.ssafy.prip.plan.dto.PlanDetailResponse;
import com.ssafy.prip.plan.dto.PlanInfoDto;
import com.ssafy.prip.plan.dto.UpdatePlanRequest;
import com.ssafy.prip.plan.enums.Region;
import com.ssafy.prip.plan.infrastructure.PlanRepository;
import com.ssafy.prip.user.domain.User;
import java.io.IOException;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class PlanServiceImpl implements PlanService {

    private final UserDetailsServiceImpl userDetailsService;
    private final S3Service s3Service;
    private final PlanRepository planRepository;
    private final PlaceRepository placeRepository;
    @Value("${cloud.aws.s3.profileImageBucketName}")
    private String BUCKET_NAME;

    @Override
    public Page<PlanInfoDto> findPlansByRegion(String regionName, Pageable pageable) {
        Region region = Region.valueOf(regionName);
        Page<Plan> plans = planRepository.findPlansByRegionAndIsPrivateFalseOrderByIdDesc(region, pageable);
        return plans.map(PlanInfoDto::from);
    }

    @Override
    public PlanDetailResponse getPlanDetails(Long id) {
        Plan plan = planRepository.findById(id).orElseThrow(PlanNotFoundException::new);

        List<PlanDetailDto> details = plan.getPlanDetails().stream().map(planDetail -> {
            Place place = placeRepository.findById(planDetail.getPlace().getId()).orElseThrow();
            return PlanDetailDto.from(planDetail, place);
        }).toList();

        return PlanDetailResponse.builder()
                .planId(plan.getId())
                .title(plan.getTitle())
                .description(plan.getDescription())
                .region(plan.getRegion().name())
                .imageUrl(plan.getImagePath())
                .totalDays(plan.getTotalDays())
                .details(details)
                .build();
    }

    @Override
    @Transactional
    public void createPlan(PlanCreateRequest planCreateRequest, MultipartFile image) throws IOException {
        User user = userDetailsService.getUserByContextHolder();
        String imagePath = s3Service.uploadImageFile(image, BUCKET_NAME);
        Plan plan = Plan.builder()
                .title(planCreateRequest.getTitle())
                .user(user)
                .description(planCreateRequest.getDescription())
                .totalDays(planCreateRequest.getTotalDays())
                .region(Region.valueOf(planCreateRequest.getRegion()))
                .isPrivate(planCreateRequest.getIsPrivate())
                .imagePath(imagePath)
                .build();
        List<PlanDetail> planDetails = planCreateRequest.getDailyPlans()
                .stream().map(dailyPlanDto -> {
                    Place place = placeRepository.findById(dailyPlanDto.getPlaceId()).orElseThrow();
                    return PlanDetail.builder()
                            .day(dailyPlanDto.getDay())
                            .order(dailyPlanDto.getOrder())
                            .plan(plan)
                            .place(place)
                            .build();
                }).toList();
        planDetails.forEach(planDetail -> plan.addPlanDetail(planDetail));
        planRepository.save(plan);
    }

    @Override
    public List<PlanInfoDto> findPlansByUserId(Long userId) {
        return planRepository.findByUserId(userId)
                .stream()
                .map(PlanInfoDto::from)
                .toList();
    }

    @Override
    @Transactional
    public void updatePlan(UpdatePlanRequest request, MultipartFile image) throws IOException {
        String imagePath = s3Service.uploadImageFile(image, BUCKET_NAME);
        Plan plan = planRepository.findById(request.getId()).orElseThrow();

        List<PlanDetail> planDetails = request.getDailyPlans()
                .stream().map(dailyPlanDto -> {
                    Place place = placeRepository.findById(dailyPlanDto.getPlaceId()).orElseThrow();
                    return PlanDetail.builder()
                            .day(dailyPlanDto.getDay())
                            .order(dailyPlanDto.getOrder())
                            .plan(plan)
                            .place(place)
                            .build();
                }).toList();
        plan.updatePlanDetails(request.getTitle(), request.getDescription(), request.getTotalDays(), planDetails,
                imagePath);
    }
}
