package com.ssafy.enjoytrip.dto;

import lombok.*;
import java.math.BigDecimal;

@Builder
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class TripPlanInfo {
    private int tripDetailId;
    private int tripOrder;
    private BigDecimal latitude;
    private BigDecimal longitude;
    private String location;
    private int tripPlanId;
    private BigDecimal representLatitude;
    private BigDecimal representLongitude;
    private String planTitle;
    private String content;
    private String representLocation;
}
