package com.ssafy.prip.plan.dto;

import java.util.List;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class PlanDetailResponse {
    private Long planId;
    private Integer totalDays;
    private List<PlanDetailDto> details;
}
