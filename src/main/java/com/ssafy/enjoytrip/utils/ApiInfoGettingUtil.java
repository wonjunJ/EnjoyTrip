package com.ssafy.enjoytrip.utils;

import groovy.util.logging.Slf4j;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Slf4j
@Component
public class ApiInfoGettingUtil {

    public <T> List<T> getDtoAsList(String apiUrl, T mapDto){
        WebClient webClient = WebClient.builder()
                .build();

        return webClient.get()
                .uri(apiUrl)
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<T>>() {})
                .block();
    }

    public <T> T getDtoAsObject(String apiUrl, T mapDto){
        return getDtoAsList(apiUrl, mapDto).get(0);
    }
}
