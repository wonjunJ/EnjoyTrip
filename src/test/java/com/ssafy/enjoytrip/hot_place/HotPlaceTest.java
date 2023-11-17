package com.ssafy.enjoytrip.hot_place;

import com.ssafy.enjoytrip.ApiTest;
import com.ssafy.enjoytrip.common.CommonSteps;
import com.ssafy.enjoytrip.dto.request.UserLoginRequest;
import com.ssafy.enjoytrip.user.UserSteps;
import io.restassured.response.ExtractableResponse;
import io.restassured.response.Response;
import io.restassured.specification.MultiPartSpecification;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;

import java.util.List;

import static com.ssafy.enjoytrip.hot_place.HotPlaceSteps.*;
import static io.restassured.RestAssured.given;

public class HotPlaceTest extends ApiTest {

    @Test
    void 핫플레이스_등록_성공_200(){

        String token = 로그인_토큰요청();

        RequestSpecification request = given()
                .contentType(MediaType.MULTIPART_FORM_DATA_VALUE)
                .header("Authorization", token)
                .multiPart(CommonSteps.multipartText("location", location))
                .multiPart("latitude", latitude)
                .multiPart("longitude", longitude)
                .multiPart(CommonSteps.multipartText("visitTime", visitTime))
                .multiPart(CommonSteps.multipartText("placeType", placeType))
                .multiPart(CommonSteps.multipartText("content", content));

        List<MultiPartSpecification> multiPartSpecificationList = CommonSteps.이미지_파일정보_생성("imageFiles");

        for(MultiPartSpecification specification : multiPartSpecificationList){
            request = request.multiPart(specification);
        }

        ExtractableResponse<Response> response = request.when()
                .post("/hot-place/regist")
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
