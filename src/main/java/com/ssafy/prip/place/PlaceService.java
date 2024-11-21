package com.ssafy.prip.place;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PlaceService {
    Page<PlaceDto> getPlacesByRegionAndContentType(String region, String contentType, Pageable pageable);

    Page<PlaceDto> getNearbyPlaces(Double latitude, Double longitude, String region, Pageable pageable);
}
