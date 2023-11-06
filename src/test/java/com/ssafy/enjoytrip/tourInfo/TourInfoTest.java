package com.ssafy.enjoytrip.tourInfo;

import com.ssafy.enjoytrip.ApiTest;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.ExtractableResponse;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

import static io.restassured.RestAssured.config;
import static io.restassured.RestAssured.given;
import static io.restassured.config.EncoderConfig.encoderConfig;
import static org.assertj.core.api.Assertions.assertThat;

public class TourInfoTest extends ApiTest {

    @Test
    void 투어정보_지역코드_받아오기_200(){
        ExtractableResponse<Response> response = given()
                .when()
                .get("/tour/basic/area-code")
                .then()
                .assertThat()
                .statusCode(HttpStatus.OK.value())
                .log().all().extract();

        JsonPath jsonPath = response.jsonPath();
        assertThat(jsonPath.getList("").size()).isEqualTo(17);
    }

    @Test
    void 투어정보_API에서_받아오기_200(){
        ExtractableResponse<Response> response = given()
                .param("areaCode", 4)
                .when()
                .get("/tour/basic/info")
                .then()
                .assertThat()
                .statusCode(HttpStatus.OK.value())
                .log().all().extract();

        JsonPath jsonPath = response.jsonPath();
        assertThat(jsonPath.getList("").size()).isEqualTo(10);
    }

    @Test
    void 투어_사진_API에서_받아오기_200(){
        ExtractableResponse<Response> response = given()
                .config(config().encoderConfig(encoderConfig()
                        .encodeContentTypeAs("x-www-form-urlencoded", ContentType.URLENC)
                        .defaultContentCharset("UTF-8")))
                .param("keyword", "경복궁")
                .when()
                .get("/tour/photo")
                .then()
                .assertThat()
                .statusCode(HttpStatus.OK.value())
                .log().all().extract();

        JsonPath jsonPath = response.jsonPath();
        assertThat(jsonPath.getList("").size()).isEqualTo(10);
    }
}
