package com.ssafy.enjoytrip.controller;

import com.ssafy.enjoytrip.dto.PickPlace;
import com.ssafy.enjoytrip.dto.User;
import com.ssafy.enjoytrip.service.PickPlaceService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
@RequiredArgsConstructor
public class PickPlaceController {

    private final PickPlaceService pickPlaceService;

    @PostMapping("")
    public PickPlace addPickPlace(@AuthenticationPrincipal User user, @Valid @RequestBody PickPlace pickPlace){
        return pickPlaceService.addPickPlace(user, pickPlace);
    }

}
