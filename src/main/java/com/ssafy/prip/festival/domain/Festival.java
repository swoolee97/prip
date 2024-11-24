package com.ssafy.prip.festival.domain;

import com.ssafy.prip.festival.dto.FestivalCommonApiResponse;
import com.ssafy.prip.festival.dto.FestivalDetailApiResponse;
import com.ssafy.prip.festival.dto.FestivalInfoApiResponse.Item;
import com.ssafy.prip.festival.dto.FestivalIntroApiResponse;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.util.Optional;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.DynamicInsert;

@Entity
@Builder
@Getter
@AllArgsConstructor
@NoArgsConstructor
@DynamicInsert
@Table(name = "festival")
public class Festival {
    @Id
    private String id;

    @Column(name = "first_address")
    private String firstAddress;

    @Column(name = "second_address")
    private String secondAddress;

    @Column(name = "title")
    private String title;

    @Column(name = "start_date")
    private String startDate;

    @Column(name = "end_date")
    private String endDate;

    @Column(name = "first_image_path")
    private String firstImagePath;

    @Column(name = "second_image_path")
    private String secondImagePath;

    @Column(name = "latitude", nullable = false, precision = 12, scale = 10)
    private BigDecimal latitude;

    @Column(name = "longitude", nullable = false, precision = 13, scale = 10)
    private BigDecimal longitude;

    @Column(name = "description")
    private String description;

    @Column(name = "sponsor")
    private String sponsor;

    @Column(name = "sponsor_tel")
    private String sponsorTel;

    @Column(name = "play_time")
    private String playTime;

    @Column(name = "event_place")
    private String eventPlace;

    @Column(name = "event_homepage")
    private String eventHomepage;

    @Column(name = "age_limit")
    private String ageLimit;

    @Column(name = "booking_place")
    private String bookingPlace;

    @Column(name = "place_info")
    private String placeInfo;

    @Column(name = "sub_event")
    private String subEvent;

    @Column(name = "program")
    private String program;

    @Column(name = "use_time_festival")
    private String useTimeFestival;

    @Column(name = "spend_time_festival")
    private String spendTimeFestival;

    @Column(name = "festival_grade")
    private String festivalGrade;

    @Column(name = "serial_num")
    private String serialNum;

    @Column(name = "info_name")
    private String infoName;

    @Column(name = "info_text")
    private String infoText;

    public static Festival from(Item item, String description) {
        return Festival.builder()
                .id(item.getContentid())
                .firstAddress(item.getAddr1())
                .secondAddress(item.getAddr2())
                .title(item.getTitle())
                .startDate(item.getEventstartdate())
                .endDate(item.getEventenddate())
                .firstImagePath(item.getFirstimage())
                .secondImagePath(item.getFirstimage2())
                .latitude(convertCoordinate(item.getMapy()))
                .longitude(convertCoordinate(item.getMapx()))
                .description(description)
                .build();
    }

    public static Festival from(FestivalCommonApiResponse commonApiResponse,
                                FestivalIntroApiResponse introApiResponse,
                                FestivalDetailApiResponse detailApiResponse) {
        FestivalCommonApiResponse.Item commonApiItem =
                Optional.ofNullable(commonApiResponse)
                        .map(FestivalCommonApiResponse::getResponse)
                        .map(FestivalCommonApiResponse.Response::getBody)
                        .map(FestivalCommonApiResponse.Body::getItems)
                        .map(FestivalCommonApiResponse.Items::getItem)
                        .filter(items -> !items.isEmpty())
                        .map(items -> items.get(0))
                        .orElse(null);

        FestivalIntroApiResponse.Item introApiItem =
                Optional.ofNullable(introApiResponse)
                        .map(FestivalIntroApiResponse::getResponse)
                        .map(FestivalIntroApiResponse.Response::getBody)
                        .map(FestivalIntroApiResponse.Body::getItems)
                        .map(FestivalIntroApiResponse.Items::getItem)
                        .filter(items -> !items.isEmpty())
                        .map(items -> items.get(0))
                        .orElse(null);

        FestivalDetailApiResponse.Item detailApiItem =
                Optional.ofNullable(detailApiResponse)
                        .map(FestivalDetailApiResponse::getResponse)
                        .map(FestivalDetailApiResponse.Response::getBody)
                        .map(FestivalDetailApiResponse.Body::getItems)
                        .map(FestivalDetailApiResponse.Items::getItem)
                        .filter(items -> !items.isEmpty())
                        .map(items -> items.get(0))
                        .orElse(null);

        return Festival.builder()
                .id(commonApiItem != null ? commonApiItem.getContentid() : null)
                .firstAddress(commonApiItem != null ? commonApiItem.getAddr1() : null)
                .secondAddress(commonApiItem != null ? commonApiItem.getAddr2() : null)
                .title(commonApiItem != null ? commonApiItem.getTitle() : null)
                .startDate(introApiItem != null ? introApiItem.getEventstartdate() : null)
                .endDate(introApiItem != null ? introApiItem.getEventenddate() : null)
                .firstImagePath(commonApiItem != null ? commonApiItem.getFirstimage() : null)
                .secondImagePath(commonApiItem != null ? commonApiItem.getFirstimage2() : null)
                .latitude(commonApiItem != null ? convertCoordinate(commonApiItem.getMapy()) : null)
                .longitude(commonApiItem != null ? convertCoordinate(commonApiItem.getMapx()) : null)
                .description(commonApiItem != null ? commonApiItem.getOverview() : null)
                .sponsor(introApiItem != null ? introApiItem.getSponsor1() : null)
                .sponsorTel(introApiItem != null ? introApiItem.getSponsor1tel() : null)
                .playTime(introApiItem != null ? introApiItem.getPlaytime() : null)
                .eventPlace(introApiItem != null ? introApiItem.getEventplace() : null)
                .eventHomepage(introApiItem != null ? introApiItem.getEventhomepage() : null)
                .ageLimit(introApiItem != null ? introApiItem.getAgelimit() : null)
                .bookingPlace(introApiItem != null ? introApiItem.getBookingplace() : null)
                .placeInfo(introApiItem != null ? introApiItem.getPlaceinfo() : null)
                .subEvent(introApiItem != null ? introApiItem.getSubevent() : null)
                .program(introApiItem != null ? introApiItem.getProgram() : null)
                .useTimeFestival(introApiItem != null ? introApiItem.getUsetimefestival() : null)
                .spendTimeFestival(introApiItem != null ? introApiItem.getSpendtimefestival() : null)
                .festivalGrade(introApiItem != null ? introApiItem.getFestivalgrade() : null)
                .serialNum(detailApiItem != null ? detailApiItem.getSerialnum() : null)
                .infoName(detailApiItem != null ? detailApiItem.getInfoname() : null)
                .infoText(detailApiItem != null ? detailApiItem.getInfotext() : null)
                .build();
    }

    private static BigDecimal convertCoordinate(String decimal) {
        return BigDecimal.valueOf(Double.valueOf(decimal));
    }

}
