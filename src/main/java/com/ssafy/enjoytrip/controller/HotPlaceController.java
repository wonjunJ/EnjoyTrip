package com.ssafy.enjoytrip.controller;

import com.ssafy.enjoytrip.dto.HotPlace;
import com.ssafy.enjoytrip.dto.request.HotPlaceRegisterRequest;
import com.ssafy.enjoytrip.dto.User;
import com.ssafy.enjoytrip.service.HotPlaceService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import springfox.documentation.annotations.ApiIgnore;

import javax.validation.Valid;

@RestController
@RequiredArgsConstructor
@RequestMapping("/hot-place")
@Api(value = "SSAFY" , tags = {"핫플레이스"})
public class HotPlaceController {

    private final HotPlaceService hotPlaceService;

    @PostMapping("/regist")
    @ApiOperation(value = "핫플레이스 등록", response = HotPlace.class)
    public HotPlace registerHotPlace(@ApiIgnore @AuthenticationPrincipal User user, @Valid @ModelAttribute HotPlaceRegisterRequest request){
        return hotPlaceService.registerHotPlace(user, request);
    }
}
