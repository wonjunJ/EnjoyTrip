package com.ssafy.enjoytrip.common;

import io.restassured.builder.MultiPartSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.MultiPartSpecification;

import java.nio.charset.StandardCharsets;

public class CommonSteps {
    public static MultiPartSpecification multipartText(String controlName, String text){
        return new MultiPartSpecBuilder(text)
                .controlName(controlName)
                .mimeType(String.valueOf(ContentType.TEXT))
                .charset(StandardCharsets.UTF_8)
                .build();
    }
}
