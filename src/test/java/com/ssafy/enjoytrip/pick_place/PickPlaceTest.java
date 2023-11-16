package com.ssafy.enjoytrip.pick_place;

import com.ssafy.enjoytrip.ApiTest;
import com.ssafy.enjoytrip.dto.request.UserLoginRequest;
import com.ssafy.enjoytrip.user.UserSteps;
import io.restassured.response.ExtractableResponse;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;

import static com.ssafy.enjoytrip.pick_place.PickPlaceSteps.장소_찜하기_정보_생성;
import static com.ssafy.enjoytrip.user.UserSteps.HEADER_AUTH;
import static io.restassured.RestAssured.given;

public class PickPlaceTest extends ApiTest {

    @Test
    void 유저_장소_찜하기_추가_성공_200(){

        String token = 로그인_토큰요청();

        given()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .header(HEADER_AUTH, token)
                .body(장소_찜하기_정보_생성())
                .when()
                .post("/pick")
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
