package com.ssafy.enjoytrip.controller;

import com.ssafy.enjoytrip.dto.ElectricCharger;
import com.ssafy.enjoytrip.service.ElectricCarService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/tour/electric-car")
@Api(value = "SSAFY" , tags = {"ELECTRIC-CHARGE"})
public class ElectricCarInfoController {

    private final ElectricCarService electricCarService;

    @ApiOperation(value = "주소 키워드와 페이지 장수를 입력받아, 주변의 전기차 충전소 정보를 제공합니다.", response = List.class)
    @GetMapping("/")
    public List<ElectricCharger> electricChargerInfo(@RequestParam String address,
                                                     @RequestParam(required = false, defaultValue = "1") Integer pageNumber){
        return electricCarService.getElectricChargerInfo(address, pageNumber);
    }
}
