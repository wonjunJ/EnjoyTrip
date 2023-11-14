package com.ssafy.enjoytrip.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TripDetail {
    private int tripDetailId;
    private int tripOrder;
    private BigDecimal latitude;
    private BigDecimal longitude;
    private String location;
    private int tripPlanId;
}
