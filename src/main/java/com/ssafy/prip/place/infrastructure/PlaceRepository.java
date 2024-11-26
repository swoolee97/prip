package com.ssafy.prip.place.infrastructure;

import com.ssafy.prip.place.domain.Place;
import com.ssafy.prip.plan.enums.ContentType;
import com.ssafy.prip.plan.enums.Region;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface PlaceRepository extends JpaRepository<Place, Integer> {
    Page<Place> getPlacesByRegionAndContentType(Region region, ContentType contentType, Pageable pageable);

    @Query(value = """
            SELECT * 
            FROM place p 
            WHERE 
                6371 * 
                ACOS(
                    COS(RADIANS(:latitude)) * COS(RADIANS(p.latitude)) * 
                    COS(RADIANS(p.longitude) - RADIANS(:longitude)) + 
                    SIN(RADIANS(:latitude)) * SIN(RADIANS(p.latitude))
                ) <= 1
                AND p.region = :region
            """, nativeQuery = true)
    Page<Place> findNearbyPlaces(Double longitude, Double latitude, String region, Pageable pageable);

    Page<Place> findPlacesByRegionAndNameLike(Region region, String keyword, Pageable pageable);
}
