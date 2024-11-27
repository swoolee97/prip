package com.ssafy.prip.plan.infrastructure;

import com.ssafy.prip.plan.domain.Plan;
import com.ssafy.prip.plan.enums.Region;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlanRepository extends JpaRepository<Plan, Long> {
    Page<Plan> findPlansByRegionAndIsPrivateFalseOrderByIdDesc(Region region, Pageable pageable);

    List<Plan> findByUserId(Long userId);
}
