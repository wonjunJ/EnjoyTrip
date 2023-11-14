package com.ssafy.enjoytrip.tour_plan;

import com.ssafy.enjoytrip.dto.TripPlan;

import java.math.BigDecimal;

public class TripPlanSteps {

    static final BigDecimal latitude = BigDecimal.valueOf(37.5125);
    static final BigDecimal longitude = BigDecimal.valueOf(127.102778);

    static final String planTitle = "서울 여행";
    static final String content = "너무 재밌다~~ ㅋㅋ";
    static final String location = "롯데월드타워";

    public static TripPlan 여행정보_최초등록_정보_생성(){
        return TripPlan.builder()
                .representLatitude(latitude)
                .representLongitude(longitude)
                .representLocation(location)
                .planTitle(planTitle)
                .content(content)
                .build();
    }

    public static TripPlan 여행정보_최초등록_컨텐츠_누락(){
        return TripPlan.builder()
                .representLatitude(latitude)
                .representLongitude(longitude)
                .representLocation(location)
                .planTitle(planTitle)
                .build();

    }

}
