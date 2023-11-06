package com.ssafy.enjoytrip.controller;

import com.ssafy.enjoytrip.dto.AreaCode;
import com.ssafy.enjoytrip.dto.TourInfo;
import com.ssafy.enjoytrip.service.TourInfoService;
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
@RequestMapping("/tour")
@Api(value = "SSAFY" , tags = {"TOUR-INFO"})
public class TourInfoController {

    private final TourInfoService tourInfoService;

    @ApiOperation(value = "각 지역들의 지역 코드를 반환합니다.", response = List.class)
    @GetMapping("/basic/area-code")
    public List<AreaCode> areaInfo(){
        return tourInfoService.getAreaInfo();
    }


    @ApiOperation(value = "해당 조건으로 검색한 관광, 먹거리 등의 정보를 반환합니다.", response = List.class)
    @GetMapping("/basic/info")
    public List<TourInfo> tourInfo(@RequestParam(required = false) Integer areaCode,
                                   @RequestParam(required = false) Integer contentTypeId,
                                   @RequestParam(required = false) String keyword){

        return tourInfoService.getTourInfo(areaCode, contentTypeId, keyword);
    }

    @GetMapping("/photo")
    public void tourPhoto(){

    }

    @GetMapping("/weather/info")
    public void weatherInfo(){}

    @GetMapping("/weather/sun-rise-set-time")
    public void sunTime(){}

    @GetMapping("/electric-car-info")
    public void electricCarInfo(){

    }
}
