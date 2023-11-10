package com.ssafy.enjoytrip.dto;

import lombok.*;

import java.math.BigDecimal;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class HotPlace {
    private Integer hotPlaceId;
    private String location;
    private String userId;
    private BigDecimal latitude;
    private BigDecimal longitude;
    private String visitTime;
    private String placeType;
    private String content;
}
