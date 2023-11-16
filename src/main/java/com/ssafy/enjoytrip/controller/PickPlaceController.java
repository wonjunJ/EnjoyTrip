package com.ssafy.enjoytrip.controller;

import com.ssafy.enjoytrip.service.PickPlaceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class PickPlaceController {

    private final PickPlaceService pickPlaceService;
}
