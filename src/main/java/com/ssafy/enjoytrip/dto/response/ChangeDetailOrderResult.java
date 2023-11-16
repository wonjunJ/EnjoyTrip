package com.ssafy.enjoytrip.dto.response;

import com.ssafy.enjoytrip.dto.TripDetail;
import lombok.*;

import javax.validation.constraints.NotNull;

@Builder
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ChangeDetailOrderResult {
    public TripDetail detailA;
    public TripDetail detailB;
}
