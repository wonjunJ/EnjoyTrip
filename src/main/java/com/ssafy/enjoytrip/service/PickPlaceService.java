package com.ssafy.enjoytrip.service;

import com.ssafy.enjoytrip.repository.PickPlaceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PickPlaceService {

    private final PickPlaceRepository pickPlaceRepository;
}
