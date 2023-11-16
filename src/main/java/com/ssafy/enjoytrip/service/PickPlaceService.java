package com.ssafy.enjoytrip.service;

import com.ssafy.enjoytrip.dto.PickPlace;
import com.ssafy.enjoytrip.dto.User;
import com.ssafy.enjoytrip.dto.request.ChangePickPlaceMemoRequest;
import com.ssafy.enjoytrip.exception.pickPlace.PickPlaceNotFoundException;
import com.ssafy.enjoytrip.exception.user.UserNotQualifiedException;
import com.ssafy.enjoytrip.repository.PickPlaceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class PickPlaceService {

    private final PickPlaceRepository pickPlaceRepository;


    @Transactional
    public PickPlace addPickPlace(User user, PickPlace pickPlace){
        pickPlaceRepository.addPickPlace(pickPlace);
        pickPlaceRepository.connectUserAndPick(infoMap(user, pickPlace.getPickPlaceId()));
        return pickPlace;
    }

    public List<PickPlace> getUsersPickPlace(User user) {
        return pickPlaceRepository.getUsersPickPlace(user.getUser_id());
    }

    public PickPlace modifyPickPlaceMemo(User user, ChangePickPlaceMemoRequest request){
        checkExistPick(request.getPickPlaceId());
        checkValidUser(user, request.getPickPlaceId());

        pickPlaceRepository.modifyPickPlaceMemo(request);
        return pickPlaceRepository.getOnePickPlace(request.getPickPlaceId());
    }

    @Transactional
    public PickPlace deletePickPlace(User user, PickPlace pickPlace){
        checkExistPick(pickPlace.getPickPlaceId());
        checkValidUser(user, pickPlace.getPickPlaceId());

        pickPlaceRepository.deletePickPlace(pickPlace.getPickPlaceId());
        pickPlace.setPickPlaceId(0);
        return pickPlace;
    }

    private void checkExistPick(Integer pickPlaceId){
        boolean notExistPick = pickPlaceRepository.checkExistPick(pickPlaceId) == 0;

        if(notExistPick){
            throw new PickPlaceNotFoundException("해당되는 찜한 플레이스 기록이 없습니다.");
        }
    }

    private void checkValidUser(User user, Integer pickPlaceId){
        boolean notValidUser = pickPlaceRepository.checkValidUser(infoMap(user, pickPlaceId)) == 0;

        if(notValidUser){
            throw new UserNotQualifiedException("해당 유저가 찜한 장소가 아닙니다.");
        }
    }

    private Map<String, Object> infoMap(User user, Integer pickPlaceId){
        Map<String, Object> connectMap = new HashMap<>();
        connectMap.put("userId", user.getUser_id());
        connectMap.put("pickPlaceId", pickPlaceId);
        return connectMap;
    }
}
