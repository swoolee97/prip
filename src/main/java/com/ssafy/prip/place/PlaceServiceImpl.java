package com.ssafy.prip.place;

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
}
