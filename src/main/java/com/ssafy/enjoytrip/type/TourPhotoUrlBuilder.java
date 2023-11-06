package com.ssafy.enjoytrip.type;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

@Component
@PropertySource(value = "api.properties")
@Getter
public class TourPhotoUrlBuilder {

    @Value("${api.basic.tour.photo.url}")
    private String photoUrl;

    @Value("${api.basic.tour.photo.decode.key}")
    private String decodedServiceKey;

    private final StringBuilder builder;
    public TourPhotoUrlBuilder(){
        builder = new StringBuilder();
    }

    public String tourPhotoUrl(String keyword){
        return photoUrl
                .concat("&serviceKey=")
                .concat(decodedServiceKey)
                .concat("&keyword=")
                .concat(keyword);
    }

}
