package com.ssafy.enjoytrip.service;

import com.ssafy.enjoytrip.dto.PickPlace;
import com.ssafy.enjoytrip.dto.User;
import com.ssafy.enjoytrip.repository.PickPlaceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
@RequestMapping("/pick")
public class PickPlaceService {

    private final PickPlaceRepository pickPlaceRepository;

    @Transactional
    public PickPlace addPickPlace(User user, PickPlace pickPlace){
        pickPlaceRepository.addPickPlace(pickPlace);
        pickPlaceRepository.connectUserAndPick(connectMap(user, pickPlace.getPickPlaceId()));
        return pickPlace;
    }

    private Map<String, Object> connectMap(User user, Integer pickPlaceId){
        Map<String, Object> connectMap = new HashMap<>();
        connectMap.put("userId", user.getUser_id());
        connectMap.put("pickPlaceId", pickPlaceId);
        return connectMap;
    }
}
