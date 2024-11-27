package com.ssafy.prip.plan.dto;

import com.ssafy.prip.plan.domain.PlanDetail;
import lombok.Getter;

@Getter
public class DailyPlanDto {
    private Integer placeId;
    private Integer day;
    private Integer order;

    public static PlanDetail to(DailyPlanDto dailyPlanDto) {
        return PlanDetail.builder()
                .day(dailyPlanDto.getDay())
                .order(dailyPlanDto.getOrder())
                .build();
    }

}
