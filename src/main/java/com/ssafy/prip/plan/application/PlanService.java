package com.ssafy.prip.plan.application;

import com.ssafy.prip.plan.dto.PlanCreateRequest;
import com.ssafy.prip.plan.dto.PlanDetailResponse;
import com.ssafy.prip.plan.dto.PlanInfoDto;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PlanService {
    Page<PlanInfoDto> findPlansByRegion(String regionName, Pageable pageable);

    PlanDetailResponse getPlanDetails(Long id);

    void createPlan(PlanCreateRequest planCreateRequest);

    List<PlanInfoDto> findPlansByUserId(Long userId);
}
