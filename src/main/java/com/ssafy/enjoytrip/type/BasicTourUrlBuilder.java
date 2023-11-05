package com.ssafy.enjoytrip.type;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

@Component
@PropertySource(value = "api.properties")
@Getter
public class BasicTourUrlBuilder {

    @Value("${api.basic.tour.area.url}")
    private String areaUrl;

    @Value("${api.basic.tour.service.url}")
    private String baseUrl;

    @Value("${api.basic.tour.service.decode.key}")
    private String decodedServiceKey;

    private final StringBuilder builder;
    private String basicQueryString;
    private String areaCodeQuery;
    public BasicTourUrlBuilder(){
        builder = new StringBuilder();
    }

    public void init(){
        basicQueryString = "serviceKey=".concat(decodedServiceKey).concat("&numOfRows=10&pageNo=1&MobileOS=ETC&MobileApp=AppTest&_type=json&listYN=Y&arrange=A");
        areaCodeQuery = decodedServiceKey.concat("&numOfRows=20&pageNo=1&MobileOS=ETC&MobileApp=AppTest&_type=json");
    }

    public String areaCodeApiUrl(){
        init();
        return areaUrl + decodedServiceKey + areaCodeQuery;
    }

    public String infoApiUrl(Integer areaCode, Integer contentType, String keyword){
        init();
        builder.delete(0, builder.length());
        builder.append(baseUrl);

        if(keyword != null){
            builder.append("searchKeyword1");
        }else{
            builder.append("areaBasedList1");
        }

        builder.append("?").append(makeQueryString(areaCode, contentType));
        return builder.toString();

    }
    private String makeQueryString(Integer areaCode, Integer contentType){
        StringBuilder result = new StringBuilder();
        result.append(basicQueryString);

        if(areaCode != null){
            result.append("&areaCode=").append(areaCode);
        }

        if(contentType != null){
            result.append("&contentTypeId=").append(contentType);
        }

        return result.toString();
    }
}
