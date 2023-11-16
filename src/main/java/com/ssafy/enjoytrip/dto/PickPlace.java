package com.ssafy.enjoytrip.dto;

import lombok.*;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PickPlace {

    private int pickPlaceId;

    @NotNull(message = "장소 이름은 필수 값입니다.")
    private String location;

    @NotNull(message = "위도 값은 필수 값입니다.")
    private BigDecimal latitude;

    @NotNull(message = "경도 값은 필수 값입니다.")
    private BigDecimal longitude;

    @Builder.Default
    private String memo = "";
}
