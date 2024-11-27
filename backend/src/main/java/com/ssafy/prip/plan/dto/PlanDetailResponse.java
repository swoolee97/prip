package com.ssafy.prip.plan.dto;

import java.util.List;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class PlanDetailResponse {
    private Long planId;
    private String title;
    private String description;
    private Integer totalDays;
    private String region;
    private String imageUrl;
    private List<PlanDetailDto> details;
}
