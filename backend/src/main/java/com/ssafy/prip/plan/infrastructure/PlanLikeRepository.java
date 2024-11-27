package com.ssafy.prip.plan.infrastructure;

import com.ssafy.prip.plan.domain.Plan;
import com.ssafy.prip.plan.domain.PlanLike;
import com.ssafy.prip.user.domain.User;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlanLikeRepository extends JpaRepository<PlanLike, Long> {
    Optional<PlanLike> findPlanLikeByUserAndPlan(User user, Plan plan);
}
