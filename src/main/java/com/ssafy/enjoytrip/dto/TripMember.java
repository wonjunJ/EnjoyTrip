package com.ssafy.enjoytrip.dto;

import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TripMember {
    private Integer tripPlanId;
    private String userId;
}
