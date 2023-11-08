package com.ssafy.enjoytrip.electric_car;

import com.ssafy.enjoytrip.ApiTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

import static io.restassured.RestAssured.config;
import static io.restassured.RestAssured.given;
import static io.restassured.config.EncoderConfig.encoderConfig;

/**
 * @author WhalesBob
 * @since 2023-11-07
 */
public class ElectricChargeTest extends ApiTest {

    @Test
    void 전기차_충전소_정보_반환_200(){
        given()
                .config(config().encoderConfig(encoderConfig()
                    .encodeContentTypeAs("x-www-form-urlencoded", ContentType.URLENC)
                    .defaultContentCharset("UTF-8")))
                .param("pageNumber", 2)
                .param("address", "대구광역시 달서구")
                .when()
                .get("/tour/electric-car")
                .then()
                .assertThat()
                .statusCode(HttpStatus.OK.value())
                .log().all().extract();
    }

    @Test
    void 전기차_충전소_정보_쪽수없이_반환_200(){
        given()
                .config(config().encoderConfig(encoderConfig()
                        .encodeContentTypeAs("x-www-form-urlencoded", ContentType.URLENC)
                        .defaultContentCharset("UTF-8")))
                .param("address", "대구광역시 북구 산격동")
                .when()
                .get("/tour/electric-car")
                .then()
                .assertThat()
                .statusCode(HttpStatus.OK.value())
                .log().all().extract();
    }
}