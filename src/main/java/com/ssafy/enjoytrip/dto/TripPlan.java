package com.ssafy.enjoytrip.dto;

import lombok.*;
import org.hibernate.validator.constraints.Length;
import org.springframework.format.annotation.NumberFormat;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TripPlan {

    private Integer tripPlanId;

    @NotNull(message = "대표 위도를 입력해야 합니다.")
    @NumberFormat(style = NumberFormat.Style.NUMBER)
    private BigDecimal representLatitude;

    @NotNull(message = "대표 경도를 입력해야 합니다.")
    @NumberFormat(style = NumberFormat.Style.NUMBER)
    private BigDecimal representLongitude;

    @NotBlank(message = "이름을 최소 1글자 이상 입력해야 합니다.")
    @NotNull(message =  "이름을 입력해 주세요.")
    @Length(max = 50)
    private String planTitle;

    @Builder.Default
    private String content = "";

    @Builder.Default
    private String representLocation = "";
}
