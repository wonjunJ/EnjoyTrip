package com.ssafy.enjoytrip.service;

import com.ssafy.enjoytrip.dto.ElectricCharger;
import com.ssafy.enjoytrip.type.urlBuilder.ElectricChargeUrlBuilder;
import com.ssafy.enjoytrip.utils.ApiInfoGetter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ElectricCarService {

    private final ElectricChargeUrlBuilder urlBuilder;
    private final ApiInfoGetter apiInfoGetter;

    private String[] jsonFindPath = new String[]{"response", "body", "items"};
    private String arrayPath = "item";

    public List<ElectricCharger> getElectricChargerInfo(String address, int pageNumber){
        String url = urlBuilder.chargerApiUrl(address, pageNumber);
        return apiInfoGetter.getDtoListFromXML(url, null, new ElectricCharger(), jsonFindPath, arrayPath);
    }
}
