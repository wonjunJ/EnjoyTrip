package com.ssafy.enjoytrip.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(value = "ElectricCharger", description = "전기자동차 충전소에 대한 정보를 나타냅니다.")
public class ElectricCharger {

    @ApiModelProperty(value = "운영 기관 아이디")
    private String busiId;

    @ApiModelProperty(value = "충전소 아이디")
    private String statId;

    @ApiModelProperty(value = "충전기 아이디")
    private String chgerId;

    @ApiModelProperty(value = "충전기 상태")
    private String stat;

    @ApiModelProperty(value = "상태 갱신 일시")
    private String statUpdDt;

    @ApiModelProperty(value = "마지막 충전시작일시")
    private String lastTsdt;

    @ApiModelProperty(value = "마지막 충전종료일시")
    private String lastTedt;

    @ApiModelProperty(value = "충전중 시작일시")
    private String nowTsdt;
}
