package com.ssafy.enjoytrip.controller;

import com.ssafy.enjoytrip.dto.PickPlace;
import com.ssafy.enjoytrip.dto.User;
import com.ssafy.enjoytrip.dto.request.ChangePickPlaceMemoRequest;
import com.ssafy.enjoytrip.service.PickPlaceService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import springfox.documentation.annotations.ApiIgnore;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/pick")
@Api(value = "SSAFY" , tags = {"장소 찜하기"})
public class PickPlaceController {

    private final PickPlaceService pickPlaceService;

    @ApiOperation(value = "유저가 찜한 여행지 정보를 가져옵니다.", response = List.class)
    @GetMapping("")
    public List<PickPlace> getUsersPickPlace(@ApiIgnore @AuthenticationPrincipal User user){
        return pickPlaceService.getUsersPickPlace(user);
    }

    @ApiOperation(value = "여행지를 찜합니다.", response = PickPlace.class)
    @PostMapping("")
    public PickPlace addPickPlace(@ApiIgnore @AuthenticationPrincipal User user, @Valid @RequestBody PickPlace pickPlace){
        return pickPlaceService.addPickPlace(user, pickPlace);
    }

    @ApiOperation(value = "찜한 여행지 정보를 수정합니다.", response = PickPlace.class)
    @PutMapping("")
    public PickPlace modifyPickPlaceMemo(@ApiIgnore @AuthenticationPrincipal User user, @RequestBody ChangePickPlaceMemoRequest request){
        return pickPlaceService.modifyPickPlaceMemo(user, request);
    }

    @ApiOperation(value = "찜한 여행지를 삭제합니다.", response = PickPlace.class)
    @DeleteMapping("")
    public PickPlace deletePickPlace(@ApiIgnore @AuthenticationPrincipal User user, @Valid @RequestBody PickPlace pickPlace){
        return pickPlaceService.deletePickPlace(user, pickPlace);
    }
}
