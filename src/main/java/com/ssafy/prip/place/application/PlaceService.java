package com.ssafy.prip.place.application;

import com.ssafy.prip.place.dto.PlaceDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PlaceService {
    Page<PlaceDto> getPlacesByRegionAndContentType(String region, String contentType, Pageable pageable);

    Page<PlaceDto> getNearbyPlaces(Double latitude, Double longitude, String region, Pageable pageable);

    Page<PlaceDto> searchPlaces(String region, String keyword, Pageable pageable);
}
