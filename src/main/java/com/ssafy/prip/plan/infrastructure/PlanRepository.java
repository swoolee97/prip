package com.ssafy.prip.plan.infrastructure;

import com.ssafy.prip.plan.domain.Plan;
import com.ssafy.prip.plan.enums.Region;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlanRepository extends JpaRepository<Plan, Long> {
    Page<Plan> findPlansByRegionAndIsPrivateFalseOrderByIdDesc(Region region, Pageable pageable);
}
