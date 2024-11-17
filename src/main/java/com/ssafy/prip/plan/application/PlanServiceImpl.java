package com.ssafy.prip.plan.application;

import com.ssafy.prip.place.Place;
import com.ssafy.prip.place.PlaceRepository;
import com.ssafy.prip.plan.PlanNotFoundException;
import com.ssafy.prip.plan.domain.Plan;
import com.ssafy.prip.plan.dto.PlanDetailDto;
import com.ssafy.prip.plan.dto.PlanDetailResponse;
import com.ssafy.prip.plan.dto.PlanInfoDto;
import com.ssafy.prip.plan.enums.Region;
import com.ssafy.prip.plan.infrastructure.PlanRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PlanServiceImpl implements PlanService {

    private final PlanRepository planRepository;
    private final PlaceRepository placeRepository;

    @Override
    public Page<PlanInfoDto> findPlansByRegion(String regionName, Pageable pageable) {
        Region region = Region.valueOf(regionName);
        Page<Plan> plans = planRepository.findPlansByRegionAndIsPrivateFalse(region, pageable);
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
                .totalDays(plan.getTotalDays())
                .details(details)
                .build();
    }
}
