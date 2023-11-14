package com.ssafy.enjoytrip.tour_plan;

import com.ssafy.enjoytrip.ApiTest;
import com.ssafy.enjoytrip.dto.request.UserLoginRequest;
import com.ssafy.enjoytrip.user.UserSteps;
import io.restassured.response.ExtractableResponse;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;

import static com.ssafy.enjoytrip.tour_plan.TripPlanSteps.여행정보_최초등록_정보_생성;
import static com.ssafy.enjoytrip.tour_plan.TripPlanSteps.여행정보_최초등록_컨텐츠_누락;
import static com.ssafy.enjoytrip.user.UserSteps.HEADER_AUTH;
import static io.restassured.RestAssured.given;

public class TripPlanTest extends ApiTest {

    @Test
    void 최초_여행계획_등록_성공_200(){
        String token = 로그인_토큰요청();

        given()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .header(HEADER_AUTH, token)
                .body(여행정보_최초등록_정보_생성())
                .when()
                .post("/plan")
                .then()
                .assertThat()
                .statusCode(HttpStatus.OK.value())
                .log().all().extract();
    }

    @Test
    void 최초_여행계획_등록_내용없음_200(){
        String token = 로그인_토큰요청();

        given()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .header(HEADER_AUTH, token)
                .body(여행정보_최초등록_컨텐츠_누락())
                .when()
                .post("/plan")
                .then()
                .assertThat()
                .statusCode(HttpStatus.OK.value())
                .log().all().extract();
    }

    @Test
    void 유저정보기반_여행계획_가져오기_200(){
        String token = 로그인_토큰요청();

        given()
                .header(HEADER_AUTH, token)
                .when()
                .get("/plan")
                .then()
                .assertThat()
                .statusCode(HttpStatus.OK.value())
                .log().all().extract();
    }



    String 로그인_토큰요청() {

        UserLoginRequest request = UserSteps.로그인_요청정보_생성();

        ExtractableResponse<Response> response = given()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .body(request)
                .when()
                .post("/user/login")
                .then()
                .assertThat()
                .statusCode(HttpStatus.OK.value())
                .log().all().extract();

        return "Bearer " + response.asString();
    }
}
