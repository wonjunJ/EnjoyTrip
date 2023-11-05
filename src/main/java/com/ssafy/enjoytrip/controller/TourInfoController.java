package com.ssafy.enjoytrip.controller;

import com.ssafy.enjoytrip.dto.AreaCode;
import com.ssafy.enjoytrip.dto.TourInfo;
import com.ssafy.enjoytrip.service.TourInfoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.awt.geom.Area;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/tour")
public class TourInfoController {

    private final TourInfoService tourInfoService;

    @GetMapping("/basic/area-code")
    public List<AreaCode> areaInfo(){
        return tourInfoService.getAreaInfo();
    }


    @GetMapping("/basic/info")
    public List<TourInfo> tourInfo(@RequestParam(required = false) Integer areaCode,
                                   @RequestParam(required = false) Integer contentTypeId,
                                   @RequestParam(required = false) String keyword){

        return tourInfoService.getTourInfo(areaCode, contentTypeId, keyword);
    }
}
