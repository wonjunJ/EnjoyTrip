package com.ssafy.enjoytrip.pick_place;

import com.ssafy.enjoytrip.dto.PickPlace;
import com.ssafy.enjoytrip.dto.User;
import com.ssafy.enjoytrip.dto.request.ChangePickPlaceMemoRequest;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class PickPlaceSteps {

    static final String location = "문학야구장";
    static final BigDecimal latitude = BigDecimal.valueOf(37.436734);
    static final BigDecimal longitude = BigDecimal.valueOf(126.690554);
    static final String memo = "테스트 메모";

    static final String changeMemo = "바꾸려는 메모";
    public static PickPlace 장소_찜하기_정보_생성(){
        return PickPlace.builder()
                .location(location)
                .latitude(latitude)
                .longitude(longitude)
                .memo(memo)
                .build();
    }

    public static PickPlace 장소_삭제_정소_생성(Integer pickPlaceId){
        return PickPlace.builder()
                .pickPlaceId(pickPlaceId)
                .location(location)
                .latitude(latitude)
                .longitude(longitude)
                .memo(memo)
                .build();
    }

    public static ChangePickPlaceMemoRequest 장소_메모_변경_생성(Integer pickPlaceId){
        return ChangePickPlaceMemoRequest.builder()
                .pickPlaceId(pickPlaceId)
                .memo(changeMemo)
                .build();
    }

    public static Map<String, Object> infoMap(User user, Integer pickPlaceId){
        Map<String, Object> connectMap = new HashMap<>();
        connectMap.put("userId", user.getUser_id());
        connectMap.put("pickPlaceId", pickPlaceId);
        return connectMap;
    }
}
