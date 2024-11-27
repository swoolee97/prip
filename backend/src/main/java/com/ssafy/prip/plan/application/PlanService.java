package com.ssafy.prip.plan.application;

import com.ssafy.prip.plan.dto.PlanCreateRequest;
import com.ssafy.prip.plan.dto.PlanDetailResponse;
import com.ssafy.prip.plan.dto.PlanInfoDto;
import com.ssafy.prip.plan.dto.PlanLikeRequest;
import com.ssafy.prip.plan.dto.UpdatePlanRequest;
import java.io.IOException;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

public interface PlanService {
    Page<PlanInfoDto> findPlansByRegion(String regionName, Pageable pageable);

    PlanDetailResponse getPlanDetails(Long id);

    void createPlan(PlanCreateRequest planCreateRequest, MultipartFile image) throws IOException;


    List<PlanInfoDto> findPlansByUserId(Long userId);

    void updatePlan(UpdatePlanRequest updatePlanRequest, MultipartFile image) throws IOException;

    void togglePlanLike(PlanLikeRequest planLikeRequest);
}
