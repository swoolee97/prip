package com.ssafy.prip.plan.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ssafy.prip.plan.application.PlanService;
import com.ssafy.prip.plan.dto.PlanCreateRequest;
import com.ssafy.prip.plan.dto.PlanDetailResponse;
import com.ssafy.prip.plan.dto.PlanInfoDto;
import com.ssafy.prip.plan.dto.PlanLikeRequest;
import com.ssafy.prip.plan.dto.UpdatePlanRequest;
import java.io.IOException;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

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

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public void createPlan(
            @RequestPart("planCreateRequest") String planCreateRequestJson,
            @RequestPart(name = "image", required = false) MultipartFile image) throws IOException {

        // JSON 데이터를 Java 객체로 변환
        ObjectMapper objectMapper = new ObjectMapper();
        PlanCreateRequest planCreateRequest = objectMapper.readValue(planCreateRequestJson, PlanCreateRequest.class);
        // 서비스 호출
        planService.createPlan(planCreateRequest, image);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<PlanInfoDto>> findPlansByUserId(@PathVariable Long userId) {
        List<PlanInfoDto> plans = planService.findPlansByUserId(userId);
        return ResponseEntity.ok(plans);
    }

    @PutMapping
    public void updatePlan(
            @RequestPart("planUpdateRequest") String planUpdateRequestJson,
            @RequestPart(name = "image", required = false) MultipartFile image) throws IOException {

        // JSON 데이터를 Java 객체로 변환
        ObjectMapper objectMapper = new ObjectMapper();
        UpdatePlanRequest updatePlanRequest = objectMapper.readValue(planUpdateRequestJson, UpdatePlanRequest.class);
        // 서비스 호출
        planService.updatePlan(updatePlanRequest, image);
    }

    @PostMapping("/like")
    public void likePlan(@RequestBody PlanLikeRequest request) {
        planService.togglePlanLike(request);
    }

}
