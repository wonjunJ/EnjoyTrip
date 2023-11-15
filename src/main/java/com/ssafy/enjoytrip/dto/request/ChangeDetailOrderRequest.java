package com.ssafy.enjoytrip.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ChangeDetailOrderRequest {

    @NotNull(message = "트립 플랜 번호를 입력해 주세요.")
    @Min(value = 1, message = "트립 플랜 번호는 1 이상이어야 합니다.")
    private Integer tripPlanId;

    @NotNull(message = "바꾸고자 하는 순서를 모두 입력해 주세요")
    @Min(value = 1, message = "바꾸고자 하는 순서는 1 이상이어야 합니다.")
    private Integer detailOrderA;

    @NotNull(message = "바꾸고자 하는 순서를 모두 입력해 주세요")
    @Min(value = 1, message = "바꾸고자 하는 순서는 1 이상이어야 합니다.")
    private Integer detailOrderB;
}
