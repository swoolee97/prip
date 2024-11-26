package com.ssafy.prip.plan.dto;

import com.ssafy.prip.place.domain.Place;
import com.ssafy.prip.plan.domain.PlanDetail;
import java.math.BigDecimal;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class PlanDetailDto {
    private Integer day;
    private Integer order;
    private String category;
    private Integer placeId;
    private String placeName;
    private String placeAddress;
    private String contentType;
    private BigDecimal longitude;
    private BigDecimal latitude;
    private String imageUrl;

    public static PlanDetailDto from(PlanDetail planDetail, Place place) {
        return PlanDetailDto.builder()
                .day(planDetail.getDay())
                .order(planDetail.getOrder())
                .category(place.getCategory())
                .placeId(place.getId())
                .placeName(place.getName())
                .placeAddress(place.getAddress())
                .longitude(place.getLongitude())
                .latitude(place.getLatitude())
                .contentType(place.getContentType().name())
                .build();
    }
}
