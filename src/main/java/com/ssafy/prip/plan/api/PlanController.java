package com.ssafy.prip.plan.api;

import com.ssafy.prip.plan.application.PlanService;
import com.ssafy.prip.plan.dto.PlanCreateRequest;
import com.ssafy.prip.plan.dto.PlanDetailResponse;
import com.ssafy.prip.plan.dto.PlanInfoDto;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/plan")
public class PlanController {

    private final PlanService planService;

    @GetMapping
    public ResponseEntity<Page<PlanInfoDto>> findPlansByRegion(@RequestParam("region") String regionName,
                                                               Pageable pageable) {
        Page<PlanInfoDto> plans = planService.findPlansByRegion(regionName, pageable);
        return ResponseEntity.ok(plans);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlanDetailResponse> getPlanDetails(@PathVariable Long id) {
        PlanDetailResponse planDetailResponse = planService.getPlanDetails(id);
        return ResponseEntity.ok(planDetailResponse);
    }

    @PostMapping
    public void createPlan(@RequestBody PlanCreateRequest planCreateRequest) {
        planService.createPlan(planCreateRequest);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<PlanInfoDto>> findPlansByUserId(@PathVariable Long userId) {
        List<PlanInfoDto> plans = planService.findPlansByUserId(userId);
        return ResponseEntity.ok(plans);
    }


}
