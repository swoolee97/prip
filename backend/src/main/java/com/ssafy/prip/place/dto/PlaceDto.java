package com.ssafy.prip.place.dto;

import com.ssafy.prip.place.domain.Place;
import java.math.BigDecimal;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder(access = AccessLevel.PRIVATE)
public class PlaceDto {
    private Integer id;
    private String name;
    private String address;
    private BigDecimal latitude;
    private BigDecimal longitude;
    private String contentType;
    private String imageUrl;

    public static PlaceDto from(Place place) {
        return PlaceDto.builder()
                .id(place.getId())
                .name(place.getName())
                .address(place.getAddress())
                .latitude(place.getLatitude())
                .longitude(place.getLongitude())
                .contentType(place.getContentType().name())
                .imageUrl(place.getImageUrl())
                .build();
    }

}
