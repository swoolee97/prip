package com.ssafy.prip.plan.dto;

import java.util.List;
import lombok.Getter;

@Getter
public class UpdatePlanRequest {
    private Long id;
    private String region;
    private String title;
    private String description;
    private Integer totalDays;
    private Boolean isPrivate;
    private List<DailyPlanDto> dailyPlans;
}
