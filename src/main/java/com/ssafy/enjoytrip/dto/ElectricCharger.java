package com.ssafy.enjoytrip.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(value = "ElectricCharger", description = "전기자동차 충전소에 대한 정보를 나타냅니다.")
public class ElectricCharger {

    @ApiModelProperty(value = "충전소 주소")
    private String addr;

    @ApiModelProperty(value = "충전기 타입")
    private Integer chargeTp;

    @ApiModelProperty(value = "충전기 아이디")
    private Integer cpId;

    @ApiModelProperty(value = "충전기 명칭")
    private String cpNm;

    @ApiModelProperty(value = "충전기 상태 코드")
    private Integer cpStat;

    @ApiModelProperty(value = "충전 방식")
    private Integer cpTp;

    @ApiModelProperty(value = "충전소 ID")
    private Integer csId;

    @ApiModelProperty(value = "충전소 명칭")
    private String csNm;

    @ApiModelProperty(value = "위도")
    private BigDecimal lat;

    @ApiModelProperty(value = "경도")
    private BigDecimal longi;

    @ApiModelProperty(value = "충전기 상태 갱신 시각")
    private String statUpdateDatetime;
}
