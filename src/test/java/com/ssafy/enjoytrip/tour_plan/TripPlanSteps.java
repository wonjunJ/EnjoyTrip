package com.ssafy.enjoytrip.tour_plan;

import com.ssafy.enjoytrip.dto.TripDetail;
import com.ssafy.enjoytrip.dto.TripPlan;
import com.ssafy.enjoytrip.dto.request.ChangeDetailOrderRequest;

import java.math.BigDecimal;

public class TripPlanSteps {

    static final BigDecimal latitude = BigDecimal.valueOf(37.5125);
    static final BigDecimal longitude = BigDecimal.valueOf(127.102778);

    static final String planTitle = "서울 여행";
    static final String content = "너무 재밌다~~ ㅋㅋ";
    static final String location = "롯데월드타워";
    static final String detailLocation = "문학야구장";
    static final BigDecimal detailLatitude = BigDecimal.valueOf(37.436734);
    static final BigDecimal detailLongitude = BigDecimal.valueOf(126.690554);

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

    public static TripDetail 여행_상세정보_내용_생성(int planId){
        return TripDetail.builder()
                .latitude(detailLatitude)
                .longitude(detailLongitude)
                .location(detailLocation)
                .tripPlanId(planId)
                .build();
    }

    public static TripDetail 여행_상세정보_삭제내용_생성(int detailId,int planId){
        return TripDetail.builder()
                .tripDetailId(detailId)
                .latitude(detailLatitude)
                .longitude(detailLongitude)
                .location(detailLocation)
                .tripPlanId(planId)
                .build();
    }

    public static ChangeDetailOrderRequest 여행_상세정보_스위칭_생성(TripDetail detailA, TripDetail detailB){
        return ChangeDetailOrderRequest.builder()
                .tripPlanId(detailA.getTripPlanId())
                .tripDetailIdA(detailA.getTripDetailId())
                .tripDetailIdB(detailB.getTripDetailId())
                .build();
    }
}
