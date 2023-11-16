package com.ssafy.enjoytrip.service;

import com.ssafy.enjoytrip.dto.HotPlace;
import com.ssafy.enjoytrip.dto.request.HotPlaceRegisterRequest;
import com.ssafy.enjoytrip.dto.User;
import com.ssafy.enjoytrip.repository.HotPlaceRepository;
import com.ssafy.enjoytrip.type.ReferenceType;
import com.ssafy.enjoytrip.utils.FileStoreUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class HotPlaceService {

    private final HotPlaceRepository hotPlaceRepository;
    private final FileStoreUtil fileStoreUtil;

    @Transactional
    public HotPlace registerHotPlace(User user, HotPlaceRegisterRequest request){

        HotPlace hotPlace = convertHotPlace(request, user);
        hotPlaceRepository.registerHotPlace(hotPlace);

        fileStoreUtil.storeFiles(request.getImageFiles(), hotPlace.getHotPlaceId(), ReferenceType.HOTPLACE);
        return hotPlace;
    }

    private HotPlace convertHotPlace(HotPlaceRegisterRequest request, User user){
        return HotPlace.builder()
                .location(request.getLocation())
                .userId(user.getUser_id())
                .latitude(request.getLatitude())
                .longitude(request.getLongitude())
                .visitTime(request.getVisitTime())
                .placeType(request.getPlaceType())
                .content(request.getContent())
                .build();
    }

}
