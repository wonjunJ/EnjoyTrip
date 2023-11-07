package com.ssafy.enjoytrip.type.urlBuilder;

/**
 * @author WhalesBob
 * @since 2023-11-07
 */

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ElectricChargeUrlBuilder {

    @Value("${api.electric.car.url}")
    private String chargerApiUrl;

    @Value("${api.electric.car.decode.key}")
    private String chargerApiSecretKey;

    public String chargerApiUrl(String address, int pageNumber){
        return chargerApiUrl
                .concat("&serviceKey=")
                .concat(chargerApiSecretKey)
                .concat("&pageNo=")
                .concat(Integer.toString(pageNumber))
                .concat("&addr=")
                .concat(address);
    }
}