package com.ssafy.prip.place.application;

import com.ssafy.prip.place.dto.PlaceDto;
import com.ssafy.prip.place.infrastructure.PlaceRepository;
import com.ssafy.prip.plan.enums.ContentType;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PlaceServiceImpl implements PlaceService {

    private final PlaceRepository placeRepository;

    @Override
    public Page<PlaceDto> getPlacesByRegionAndContentType(String region, String contentType, Pageable pageable) {
        return placeRepository.getPlacesByRegionAndContentType(
                        region,
                        ContentType.valueOf(contentType),
                        pageable)
                .map(PlaceDto::from);
    }

    @Override
    public Page<PlaceDto> getNearbyPlaces(Double latitude, Double longitude, String region, Pageable pageable) {
        return placeRepository.findNearbyPlaces(latitude, longitude, region, pageable).map(PlaceDto::from);
    }
}
