package com.ssafy.enjoytrip.user;

import com.ssafy.enjoytrip.ApiTest;
import com.ssafy.enjoytrip.dto.request.UserLoginRequest;
import io.restassured.response.ExtractableResponse;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;

import static com.ssafy.enjoytrip.user.UserSteps.HEADER_AUTH;
import static com.ssafy.enjoytrip.user.UserSteps.INVALID_TOKEN;
import static io.restassured.RestAssured.given;

public class UserLoginTest extends ApiTest {

    //@Test
    void 회원가입_요청_성공_200(){
        given()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .body(UserSteps.회원가입_정보())
                .when()
                .post("/user/join")
                .then()
                .assertThat()
                .statusCode(HttpStatus.OK.value())
                .log().all().extract();
    }

    public static String 로그인_토큰요청() {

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

    public static String 로그인_상대방_요청(){
        UserLoginRequest request = UserSteps.로그인_상대방_요청생성();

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

    @Test
    void 로그아웃_성공_200(){
        String token = 로그인_토큰요청();

        given()
                .header(HEADER_AUTH, token)
                .when()
                .get("/user/logout")
                .then()
                .assertThat()
                .statusCode(HttpStatus.OK.value())
                .log().all().extract();
    }

    @Test
    void 로그인_유효하지_않은_토큰으로_로그아웃_401(){

        given()
                .header(HEADER_AUTH, INVALID_TOKEN)
                .when()
                .get("/user/logout")
                .then()
                .assertThat()
                .statusCode(HttpStatus.UNAUTHORIZED.value())
                .log().all().extract();
    }

//    @Test
//    void
}
