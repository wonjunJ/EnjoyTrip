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

    @ApiModelProperty(value = "충전소 주소")
    private String addr;

    @ApiModelProperty(value = "충전기 타입")
    private String chargeTp;

    @ApiModelProperty(value = "충전기 아이디")
    private String cpId;

    @ApiModelProperty(value = "충전기 명칭")
    private String cpNm;

    @ApiModelProperty(value = "충전기 상태 코드")
    private String cpStat;

    @ApiModelProperty(value = "충전 방식")
    private String cpTp;

    @ApiModelProperty(value = "충전소 ID")
    private String csId;

    @ApiModelProperty(value = "충전소 명칭")
    private String csNm;

    @ApiModelProperty(value = "위도")
    private String lat;

    @ApiModelProperty(value = "경도")
    private String longi;

    @ApiModelProperty(value = "충전기 상태 갱신 시각")
    private String statUpdateDatetime;
}
