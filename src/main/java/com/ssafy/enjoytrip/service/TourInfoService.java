package com.ssafy.enjoytrip.service;

import com.ssafy.enjoytrip.dto.AreaCode;
import com.ssafy.enjoytrip.dto.TourInfo;
import com.ssafy.enjoytrip.dto.TourPhoto;
import com.ssafy.enjoytrip.type.urlBuilder.BasicTourUrlBuilder;
import com.ssafy.enjoytrip.type.urlBuilder.TourPhotoUrlBuilder;
import com.ssafy.enjoytrip.utils.ApiInfoGetter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TourInfoService {

    private final BasicTourUrlBuilder tourUrlBuilder;
    private final TourPhotoUrlBuilder photoUrlBuilder;
    private final ApiInfoGetter apiInfoGetter;

    private String[] jsonFindPath = new String[]{"response", "body", "items"};
    private String arrayPath = "item";

    public List<AreaCode> getAreaInfo(){
        String areaApiUrl = tourUrlBuilder.areaCodeApiUrl();
        return apiInfoGetter.getDtoListFromJSON(areaApiUrl, null, new AreaCode(), jsonFindPath, arrayPath);
    }

    public List<TourInfo> getTourInfo(Integer areaCode, Integer contentType, String keyword){
        String tourApiUrl = tourUrlBuilder.infoApiUrl(areaCode, contentType, keyword);
        return apiInfoGetter.getDtoListFromJSON(tourApiUrl, null, new TourInfo(), jsonFindPath, arrayPath);
    }

    public List<TourPhoto> getTourPhoto(String keyword){
        String photoApiUrl = photoUrlBuilder.tourPhotoUrl(keyword);
        return apiInfoGetter.getDtoListFromJSON(photoApiUrl, null, new TourPhoto(), jsonFindPath, arrayPath);
    }
}
