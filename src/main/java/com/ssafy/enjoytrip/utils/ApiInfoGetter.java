package com.ssafy.enjoytrip.utils;

import groovy.util.logging.Slf4j;
import lombok.RequiredArgsConstructor;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class ApiInfoGetter {

    private final ResultSetter resultSetter;

    private JSONParser parser = new JSONParser();

    public <T> List<T> getDtoAsList(String apiUrl, T objectMapper){
        List<T> resultList = new ArrayList<>();
        try{
            WebClient webClient = WebClient.builder()
                    .build();

            String result = webClient.get()
                    .uri(apiUrl)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

            JSONObject jsonObject = (JSONObject) parser.parse(result);
            JSONObject intermediate = getJsonObject(jsonObject, new String[]{"response", "body", "items"});
            JSONArray jsonArray = (JSONArray)intermediate.get("item");
            for (Object element : jsonArray) {
                Constructor<?> constructor = objectMapper.getClass().getConstructor();
                JSONObject oneJsonObject = (JSONObject) element;

                T instance = (T) constructor.newInstance();
                resultSetter.callSetterMethod(instance, oneJsonObject);
                resultList.add(instance);
            }
        }catch(Exception e){
            throw new RuntimeException(e.getMessage());
        }

        return resultList;
    }
    private JSONObject getJsonObject(JSONObject jsonObject, String[] keyArray){
        for(String key : keyArray){
            jsonObject = (JSONObject)jsonObject.get(key);
        }

        return jsonObject;
    }
}
