package com.ssafy.prip.plan.application;

import com.ssafy.prip.plan.domain.Plan;
import com.ssafy.prip.plan.dto.PlanInfoDto;
import com.ssafy.prip.plan.enums.Region;
import com.ssafy.prip.plan.infrastructure.PlanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PlanServiceImpl implements PlanService {

    private final PlanRepository planRepository;

    @Override
    public Page<PlanInfoDto> findPlansByRegion(String regionName, Pageable pageable) {
        Region region = Region.valueOf(regionName);
        Page<Plan> plans = planRepository.findPlansByRegionAndIsPrivateFalse(region, pageable);
        return plans.map(PlanInfoDto::from);
    }
}
