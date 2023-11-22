package com.ssafy.enjoytrip.dto;

import lombok.*;
import org.hibernate.validator.constraints.Length;
import org.springframework.format.annotation.NumberFormat;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Objects;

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
    @Length(max = 50, message = "플랜 이름은 50자 이하로 입력해 주세요.")
    private String planTitle;

    @Builder.Default
    private String content = "";

    @NotBlank(message = "대표 장소명을 1글자 이상 입력해야 합니다.")
    @NotNull(message = "대표 장소명을 입력해 주세요")
    @Length(max = 50, message = "대표 장소 이름은 50자 이하로 입력해 주세요.")
    private String representLocation;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TripPlan tripPlan = (TripPlan) o;
        return Objects.equals(tripPlanId, tripPlan.tripPlanId) && Objects.equals(representLatitude, tripPlan.representLatitude) && Objects.equals(representLongitude, tripPlan.representLongitude) && Objects.equals(planTitle, tripPlan.planTitle) && Objects.equals(content, tripPlan.content) && Objects.equals(representLocation, tripPlan.representLocation);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tripPlanId, representLatitude, representLongitude, planTitle, content, representLocation);
    }
}
