package com.ssafy.prip.festival.dto;

import com.ssafy.prip.festival.domain.Festival;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class FestivalDetailResponse {
    private String title;
    private String description;
    private String startDate;
    private String endDate;
    private String firstImagePath;
    private String eventPlace;
    private String sponsor;
    private String sponsorTel;
    private String eventHomepage;

    public static FestivalDetailResponse from(Festival festival) {
        return FestivalDetailResponse.builder()
                .title(festival.getTitle())
                .description(festival.getDescription())
                .startDate(festival.getStartDate())
                .endDate(festival.getEndDate())
                .firstImagePath(festival.getFirstImagePath())
                .eventPlace(festival.getEventPlace())
                .sponsor(festival.getSponsor())
                .sponsorTel(festival.getSponsorTel())
                .eventHomepage(festival.getEventHomepage())
                .build();
    }

}
