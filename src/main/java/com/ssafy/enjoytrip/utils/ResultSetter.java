package com.ssafy.enjoytrip.utils;

import org.json.JSONObject;
import org.springframework.stereotype.Component;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;

@Component
public class ResultSetter {

    private final StringBuilder builder = new StringBuilder();
    public void callSetterMethod(Object object, JSONObject jsonObject){
        try{
            Field[] fields = object.getClass().getDeclaredFields();
            Map<String, Object> jsonMap = jsonObject.toMap();

            for(Field field : fields){
                String fieldName = field.getName();

                if(jsonMap.containsKey(fieldName)){
                    Method setter = object.getClass().getMethod("set" + camelCaseToPascalCase(fieldName), field.getType());
                    setter.invoke(object, jsonObject.get(fieldName));
                }
            }
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    private String camelCaseToPascalCase(String input){
        builder.delete(0, builder.length());

        builder.append(Character.toUpperCase(input.charAt(0)));
        builder.append(input.substring(1));
        return builder.toString();
    }
}
