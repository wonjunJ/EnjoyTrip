package com.ssafy.enjoytrip.pick_place;

import com.ssafy.enjoytrip.dto.PickPlace;

import java.math.BigDecimal;

public class PickPlaceSteps {

    static final String location = "문학야구장";
    static final BigDecimal latitude = BigDecimal.valueOf(37.436734);
    static final BigDecimal longitude = BigDecimal.valueOf(126.690554);
    static final String memo = "테스트 메모";
    public static PickPlace 장소_찜하기_정보_생성(){
        return PickPlace.builder()
                .location(location)
                .latitude(latitude)
                .longitude(longitude)
                .memo(memo)
                .build();
    }
}
