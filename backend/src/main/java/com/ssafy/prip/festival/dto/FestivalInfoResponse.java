package com.ssafy.prip.festival.dto;

import com.ssafy.prip.festival.domain.Festival;
import java.math.BigDecimal;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder(access = AccessLevel.PRIVATE)
public class FestivalInfoResponse {
    private String id;
    private String title;
    private BigDecimal latitude;
    private BigDecimal longitude;

    public static FestivalInfoResponse from(Festival festival) {
        return FestivalInfoResponse.builder()
                .id(festival.getId())
                .title(festival.getTitle())
                .latitude(festival.getLatitude())
                .longitude(festival.getLongitude())
                .build();
    }

}
