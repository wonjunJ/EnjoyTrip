package com.ssafy.enjoytrip.naver_crawling;

import com.ssafy.enjoytrip.ApiTest;
import com.ssafy.enjoytrip.dto.NewsInfo;
import io.restassured.path.json.JsonPath;
import io.restassured.response.ExtractableResponse;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;
import io.restassured.http.ContentType;
import org.springframework.http.HttpStatus;

import java.util.List;

import static io.restassured.RestAssured.given;
import static io.restassured.config.EncoderConfig.encoderConfig;
import static io.restassured.RestAssured.config;
import static org.assertj.core.api.Assertions.assertThat;

/**
 * @author WhalesBob
 * @since 2023-11-05
 */
public class NaverCrawlingTest extends ApiTest {

    @Test
    void 관광지정보_네이버크롤링_성공_200(){
        ExtractableResponse<Response> response = given()
                .config(config().encoderConfig(encoderConfig()
                        .encodeContentTypeAs("x-www-form-urlencoded", ContentType.URLENC)
                        .defaultContentCharset("UTF-8")))
                .param("keyword", "경복궁")
                .when()
                .get("/news/crawl")
                .then()
                .assertThat()
                .statusCode(HttpStatus.OK.value())
                .log().all().extract();

        JsonPath jsonPath = response.jsonPath();
        List<NewsInfo> resultList = jsonPath.getList("", NewsInfo.class);
        for(NewsInfo info : resultList){
            assertThat(info.getNewsInfoId()).isGreaterThan(0);
        }
    }
}