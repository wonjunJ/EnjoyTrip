package com.ssafy.enjoytrip.type.urlBuilder;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

/**
 * @author WhalesBob
 * @since 2023-11-06
 */
@Component
@PropertySource(value = "api.properties")
public class TourPhotoUrlBuilder {

    @Value("${api.basic.tour.photo.url}")
    private String photoUrl;

    @Value("${api.basic.tour.photo.decode.key}")
    private String decodedKey;

    public String tourPhotoUrl(String keyword) {
        return photoUrl
                .concat("&serviceKey=")
                .concat(decodedKey)
                .concat("&keyword=")
                .concat(keyword);

    }
}