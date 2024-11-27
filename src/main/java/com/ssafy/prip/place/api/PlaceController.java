package com.ssafy.prip.place.api;

import com.ssafy.prip.place.application.PlaceService;
import com.ssafy.prip.place.dto.PlaceDto;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/place")
@RequiredArgsConstructor
public class PlaceController {

    private final PlaceService placeService;

    @GetMapping
    public ResponseEntity<Page<PlaceDto>> getPlacesByRegionAndContentType(@RequestParam String contentType,
                                                                          @RequestParam String region,
                                                                          Pageable pageable) {
        Page<PlaceDto> places = placeService.getPlacesByRegionAndContentType(region, contentType, pageable);
        return ResponseEntity.ok(places);
    }

    @GetMapping("/nearby")
    public ResponseEntity<Page<PlaceDto>> getNearbyPlaces(@RequestParam Double longitude,
                                                          @RequestParam Double latitude,
                                                          @RequestParam String region,
                                                          Pageable pageable) {
        Page<PlaceDto> places = placeService.getNearbyPlaces(longitude, latitude, region, pageable);
        return ResponseEntity.ok(places);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<PlaceDto>> searchPlaces(@RequestParam String region,
                                                       @RequestParam String keyword,
                                                       Pageable pageable) {
        Page<PlaceDto> places = placeService.searchPlaces(region, keyword, pageable);
        return ResponseEntity.ok(places);
    }

}
