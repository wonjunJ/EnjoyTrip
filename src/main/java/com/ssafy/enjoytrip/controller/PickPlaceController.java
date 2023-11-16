package com.ssafy.enjoytrip.controller;

import com.ssafy.enjoytrip.dto.PickPlace;
import com.ssafy.enjoytrip.dto.User;
import com.ssafy.enjoytrip.service.PickPlaceService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequiredArgsConstructor
@RequestMapping("/pick")
public class PickPlaceController {

    private final PickPlaceService pickPlaceService;

    @PostMapping("")
    public PickPlace addPickPlace(@AuthenticationPrincipal User user, @Valid @RequestBody PickPlace pickPlace){
        return pickPlaceService.addPickPlace(user, pickPlace);
    }

    @DeleteMapping("")
    public PickPlace deletePickPlace(@AuthenticationPrincipal User user, @Valid @RequestBody PickPlace pickPlace){
        return pickPlaceService.deletePickPlace(user, pickPlace);
    }
}
