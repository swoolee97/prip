package com.ssafy.prip.place;

import com.ssafy.prip.plan.enums.ContentType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlaceRepository extends JpaRepository<Place, Integer> {
    Page<Place> getPlacesByRegionAndContentType(String region, ContentType contentType, Pageable pageable);
}
