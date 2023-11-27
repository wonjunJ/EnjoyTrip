package com.ssafy.enjoytrip.controller;

import com.ssafy.enjoytrip.dto.PickPlace;
import com.ssafy.enjoytrip.dto.User;
import com.ssafy.enjoytrip.dto.request.ChangePickPlaceMemoRequest;
import com.ssafy.enjoytrip.service.PickPlaceService;
import io.swagger.annotations.Api;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/pick")
@Api(value = "SSAFY" , tags = {"장소 찜하기"})
public class PickPlaceController {

    private final PickPlaceService pickPlaceService;

    @GetMapping("")
    public List<PickPlace> getUsersPickPlace(@AuthenticationPrincipal User user){
        return pickPlaceService.getUsersPickPlace(user);
    }

    @PostMapping("")
    public PickPlace addPickPlace(@AuthenticationPrincipal User user, @Valid @RequestBody PickPlace pickPlace){
        return pickPlaceService.addPickPlace(user, pickPlace);
    }

    @PutMapping("")
    public PickPlace modifyPickPlaceMemo(@AuthenticationPrincipal User user, @RequestBody ChangePickPlaceMemoRequest request){
        return pickPlaceService.modifyPickPlaceMemo(user, request);
    }

    @DeleteMapping("")
    public PickPlace deletePickPlace(@AuthenticationPrincipal User user, @Valid @RequestBody PickPlace pickPlace){
        System.out.println("들어왔나??");
        return pickPlaceService.deletePickPlace(user, pickPlace);
    }
}
