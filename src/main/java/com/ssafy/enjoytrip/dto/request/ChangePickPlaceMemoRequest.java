package com.ssafy.enjoytrip.dto.request;

import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class ChangePickPlaceMemoRequest {
    private int pickPlaceId;
    private String memo;
}
