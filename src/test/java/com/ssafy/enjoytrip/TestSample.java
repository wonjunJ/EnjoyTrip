package com.ssafy.enjoytrip;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

import static io.restassured.RestAssured.given;

public class TestSample {


    @Test
    @Disabled
    void RestAssured_적용_테스트(){
        given()
                .param("name","abc")
                .when()
                .get("abcd/abc")
                .then()
                .assertThat()
                .statusCode(HttpStatus.OK.value())
                .log().all();
    }


}
