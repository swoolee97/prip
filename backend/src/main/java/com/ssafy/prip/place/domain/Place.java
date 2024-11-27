package com.ssafy.prip.place.domain;

import com.ssafy.prip.plan.enums.ContentType;
import com.ssafy.prip.plan.enums.Region;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import lombok.Getter;

@Getter
@Entity
@Table(name = "place")
public class Place {

    @Id
    private Integer id;

    private String name;

    private String address;

    @Column(name = "latitude", nullable = false, precision = 10, scale = 8)
    private BigDecimal latitude;

    @Column(name = "longitude", nullable = false, precision = 11, scale = 8)
    private BigDecimal longitude;

    private String phone;

    // 상세 카테고리
    private String category;

    @Enumerated(EnumType.STRING)
    private Region region;

    // 관광지, 음식점, 숙소
    @Column(name = "content_type")
    @Enumerated(EnumType.STRING)
    private ContentType contentType;

    @Column(name = "image_url")
    private String imageUrl;

}
