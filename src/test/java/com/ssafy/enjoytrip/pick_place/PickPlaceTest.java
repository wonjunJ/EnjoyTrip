package com.ssafy.enjoytrip.pick_place;

import com.ssafy.enjoytrip.ApiTest;
import com.ssafy.enjoytrip.dto.PickPlace;
import com.ssafy.enjoytrip.dto.User;
import com.ssafy.enjoytrip.dto.request.UserLoginRequest;
import com.ssafy.enjoytrip.repository.PickPlaceRepository;
import com.ssafy.enjoytrip.repository.UserRepository;
import com.ssafy.enjoytrip.user.UserSteps;
import io.restassured.path.json.JsonPath;
import io.restassured.response.ExtractableResponse;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;

import static com.ssafy.enjoytrip.pick_place.PickPlaceSteps.*;
import static com.ssafy.enjoytrip.user.UserSteps.HEADER_AUTH;
import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;

public class PickPlaceTest extends ApiTest {

    @Autowired
    private PickPlaceRepository pickPlaceRepository;

    @Autowired
    private UserRepository userRepository;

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

    @Test
    void 유저_장소_찜하기_취소_성공_200(){
        String token = 로그인_토큰요청();
        Integer pickPlaceId = 유저_장소_찜하기_추가(token);

        User user = userRepository.findByUserId(UserSteps.USER_ID);

        given()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .header(HEADER_AUTH, token)
                .body(장소_삭제_정소_생성(pickPlaceId))
                .when()
                .delete("/pick")
                .then()
                .assertThat()
                .statusCode(HttpStatus.OK.value())
                .log().all().extract();

        assertThat(pickPlaceRepository.checkExistPick(pickPlaceId)).isEqualTo(0);
        assertThat(pickPlaceRepository.checkValidUser(infoMap(user, pickPlaceId))).isEqualTo(0);
    }

    @Test
    void 유저_장소_찜하기_메모_변경_성공_200(){
        String token = 로그인_토큰요청();
        Integer pickPlaceId = 유저_장소_찜하기_추가(token);

        given()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .header(HEADER_AUTH, token)
                .body(장소_메모_변경_생성(pickPlaceId))
                .when()
                .patch("/pick")
                .then()
                .assertThat()
                .statusCode(HttpStatus.OK.value())
                .log().all().extract();

        PickPlace changedPickPlace = pickPlaceRepository.getOnePickPlace(pickPlaceId);
        assertThat(changedPickPlace.getMemo()).isEqualTo(changeMemo);
    }

    @Test
    void 유저_장소_찜하기_찜한내용_가져오기_성공_200(){
        String token = 로그인_토큰요청();
        유저_장소_찜하기_추가(token);

        ExtractableResponse<Response> response = given()
                .header(HEADER_AUTH, token)
                .when()
                .get("/pick")
                .then()
                .assertThat()
                .statusCode(HttpStatus.OK.value())
                .log().all().extract();

        JsonPath jsonPath = response.jsonPath();
        assertThat(jsonPath.getList("").size()).isGreaterThan(0);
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

    Integer 유저_장소_찜하기_추가(String token){
        ExtractableResponse<Response> response = given()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .header(HEADER_AUTH, token)
                .body(장소_찜하기_정보_생성())
                .when()
                .post("/pick")
                .then()
                .assertThat()
                .statusCode(HttpStatus.OK.value())
                .log().all().extract();

        JsonPath jsonPath = response.jsonPath();
        return jsonPath.getInt("pickPlaceId");
    }
}
