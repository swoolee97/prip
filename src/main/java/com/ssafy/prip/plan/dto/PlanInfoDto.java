package com.ssafy.prip.plan.dto;

import com.ssafy.prip.plan.domain.Plan;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder(access = AccessLevel.PRIVATE)
public class PlanInfoDto {
    private Long id;
    private String title;
    private String description;
    private String imageUrl;
    private boolean liked;

    public static PlanInfoDto from(Plan plan, boolean liked) {
        return PlanInfoDto.builder()
                .id(plan.getId())
                .title(plan.getTitle())
                .description(plan.getDescription())
                .imageUrl(plan.getImagePath())
                .liked(liked)
                .build();
    }
}
