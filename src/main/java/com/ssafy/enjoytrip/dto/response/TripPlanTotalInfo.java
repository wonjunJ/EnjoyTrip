package com.ssafy.enjoytrip.dto.response;

import com.ssafy.enjoytrip.dto.TripDetail;
import lombok.*;

import java.util.List;

@Builder
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class TripPlanTotalInfo {
    private Integer tripPlanId;
    private String planTitle;
    private String content;
    private List<TripDetail> tripDetailList;
}
