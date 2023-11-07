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
@ApiModel(value = "AreaCode", description = "지역 코드에 대한 정보를 나타냅니다.")
public class AreaCode {
    private Integer rnum;

    @ApiModelProperty(value = "지역 코드")
    private String code;

    @ApiModelProperty(value = "지역 이름")
    private String name;
}
