package com.ssafy.enjoytrip.utils;

import groovy.util.logging.Slf4j;
import lombok.RequiredArgsConstructor;
import org.json.simple.JSONArray;
import org.json.*;
import org.json.simple.parser.JSONParser;
import org.json.XML;
import org.json.simple.parser.ParseException;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

@Slf4j
@Component
@RequiredArgsConstructor
public class ApiInfoGetter {

    private final ResultSetter resultSetter;

    private JSONParser parser = new JSONParser();

    public <T> List<T> getDtoListFromJSON(String apiUrl, Map<String, String> headers, T objectMapper, String[] jsonFindPath, String arrayPath){
        Function<String, JSONObject> converter = (result) -> {
            try {
                return (JSONObject) parser.parse(result);
            } catch (ParseException e) {
                throw new RuntimeException(e);
            }
        };

        return getDtoAsList(apiUrl, headers, objectMapper, jsonFindPath, arrayPath, converter);
    }

    public <T> List<T> getDtoListFromXML(String apiUrl, Map<String, String> headers, T objectMapper, String[] jsonFindPath, String arrayPath){
        return getDtoAsList(apiUrl, headers, objectMapper, jsonFindPath, arrayPath, XML::toJSONObject);
    }

    public <T> List<T> getDtoAsList(String apiUrl, Map<String, String> headers, T objectMapper,
                                    String[] jsonFindPath, String arrayPath, Function<String, JSONObject> converter){
        List<T> resultList = new ArrayList<>();
        try{
            WebClient webClient = WebClient.create();

            WebClient.RequestHeadersSpec<?> webClientProcess = webClient.get()
                    .uri(apiUrl);

            if(headers != null){
                for(String key : headers.keySet()){
                    webClientProcess = webClientProcess.header(key, headers.get(key));
                }
            }

            String result = webClientProcess.retrieve()
                    .bodyToMono(String.class)
                    .block();

            JSONObject jsonObject = converter.apply(result);
            JSONObject intermediate = getJsonObject(jsonObject, jsonFindPath);
            JSONArray jsonArray = (JSONArray)intermediate.get(arrayPath);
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
        if(keyArray != null){
            for(String key : keyArray){
                jsonObject = (JSONObject)jsonObject.get(key);
            }
        }

        return jsonObject;
    }
}
