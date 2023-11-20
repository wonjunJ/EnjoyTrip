package com.ssafy.enjoytrip.tour_plan;

import com.ssafy.enjoytrip.ApiTest;
import com.ssafy.enjoytrip.dto.TripDetail;
import com.ssafy.enjoytrip.dto.TripPlan;
import com.ssafy.enjoytrip.dto.User;
import com.ssafy.enjoytrip.dto.request.UserLoginRequest;
import com.ssafy.enjoytrip.repository.TripPlanRepository;
import com.ssafy.enjoytrip.repository.UserRepository;
import com.ssafy.enjoytrip.user.UserSteps;
import io.restassured.path.json.JsonPath;
import io.restassured.response.ExtractableResponse;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;

import java.util.List;

import static com.ssafy.enjoytrip.tour_plan.TripPlanSteps.*;
import static com.ssafy.enjoytrip.user.UserSteps.HEADER_AUTH;
import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;

public class TripPlanTest extends ApiTest {

    @Autowired
    private TripPlanRepository tripPlanRepository;

    @Autowired
    private UserRepository userRepository;

    @Test
    void 최초_여행계획_등록_성공_200(){
        String token = 로그인_토큰요청();

        ExtractableResponse<Response> response = given()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .header(HEADER_AUTH, token)
                .body(여행정보_최초등록_정보_생성())
                .when()
                .post("/plan")
                .then()
                .assertThat()
                .statusCode(HttpStatus.OK.value())
                .log().all().extract();

        JsonPath jsonPath = response.jsonPath();
        int tripPlanId = jsonPath.getInt("tripPlanId");

        List<TripDetail> tourDetail = tripPlanRepository.getTripDetail(tripPlanId);
        assertThat(tourDetail.size()).isEqualTo(1);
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

    @Test
    void Trip_Detail_생성_성공_200(){
        String token = 로그인_토큰요청();
        Integer tripPlanId = 최초_여행계획_등록(token);

        ExtractableResponse<Response> response = given()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .header(HEADER_AUTH, token)
                .body(여행_상세정보_내용_생성(tripPlanId))
                .when()
                .post("/plan/detail")
                .then()
                .assertThat()
                .statusCode(HttpStatus.OK.value())
                .log().all().extract();

        JsonPath jsonPath = response.jsonPath();
        int foreignKey = jsonPath.getInt("tripPlanId");

        List<TripDetail> tourDetail = tripPlanRepository.getTripDetail(foreignKey);
        assertThat(tourDetail.size()).isEqualTo(2);
    }

    @Test
    void Trip_Detail_순서_바꾸기_성공_200(){
        String token = 로그인_토큰요청();
        Integer tripPlanId = 최초_여행계획_등록(token);
        추가_여행상세계획_등록(token, tripPlanId);

        List<TripDetail> beforeTripDetail = tripPlanRepository.getTripDetail(tripPlanId);

        given()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .header(HEADER_AUTH, token)
                .body(여행_상세정보_스위칭_생성(beforeTripDetail.get(0), beforeTripDetail.get(1)))
                .when()
                .patch("/plan/switch")
                .then()
                .assertThat()
                .statusCode(HttpStatus.OK.value())
                .log().all().extract();

        List<TripDetail> afterTripDetail = tripPlanRepository.getTripDetail(tripPlanId);
        assertThat(afterTripDetail.get(0).getTripOrder()).isGreaterThan(afterTripDetail.get(1).getTripOrder());
    }

    @Test
    void Trip_Detail_삭제_성공_200(){
        String token = 로그인_토큰요청();
        Integer tripPlanId = 최초_여행계획_등록(token);
        추가_여행상세계획_등록(token, tripPlanId);
        추가_여행상세계획_등록(token, tripPlanId);

        List<TripDetail> beforeList = tripPlanRepository.getTripDetail(tripPlanId);

        given()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .header(HEADER_AUTH, token)
                .body(여행_상세정보_삭제내용_생성(beforeList.get(1).getTripDetailId(),tripPlanId))
                .when()
                .delete("/plan/detail")
                .then()
                .assertThat()
                .statusCode(HttpStatus.OK.value())
                .log().all().extract();

        List<TripDetail> tourDetail = tripPlanRepository.getTripDetail(tripPlanId);
        assertThat(tourDetail.size()).isEqualTo(2);
        assertThat(tourDetail.get(1).getTripOrder()).isEqualTo(2);
    }

    @Test
    void 지정_플랜_삭제_성공_200(){
        String token = 로그인_토큰요청();
        Integer tripPlanId = 최초_여행계획_등록(token);
        추가_여행상세계획_등록(token, tripPlanId);

        User user = userRepository.findByUserId(UserSteps.USER_ID);
        List<TripPlan> beforePlan = tripPlanRepository.getUsersPlan(user);
        TripPlan targetPlan = beforePlan.get(beforePlan.size() - 1);

        given()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .header(HEADER_AUTH, token)
                .body(targetPlan)
                .when()
                .delete("/plan")
                .then()
                .assertThat()
                .statusCode(HttpStatus.OK.value())
                .log().all().extract();

        List<TripPlan> afterPlan = tripPlanRepository.getUsersPlan(user);
        assertThat(afterPlan.contains(targetPlan)).isFalse();

        List<TripDetail> afterPlanDetail = tripPlanRepository.getTripDetailList(tripPlanId);
        assertThat(afterPlanDetail.size()).isEqualTo(0);
    }

    @Test
    void 여행_계획_정보_조회_성공_200(){
        String token = 로그인_토큰요청();
        Integer tripPlanId = 최초_여행계획_등록(token);
        추가_여행상세계획_등록(token, tripPlanId);

        ExtractableResponse<Response> response = given()
                .header(HEADER_AUTH, token)
                .param("planId", tripPlanId)
                .when()
                .get("/plan/info")
                .then()
                .assertThat()
                .statusCode(HttpStatus.OK.value())
                .log().all().extract();

        JsonPath jsonPath = response.jsonPath();
        assertThat(jsonPath.getInt("tripPlanId")).isEqualTo(tripPlanId);
        assertThat(jsonPath.getList("tripDetailList").size()).isEqualTo(2);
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

    public static Integer 최초_여행계획_등록(String token){
        ExtractableResponse<Response> response = given()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .header(HEADER_AUTH, token)
                .body(여행정보_최초등록_정보_생성())
                .when()
                .post("/plan")
                .then()
                .assertThat()
                .statusCode(HttpStatus.OK.value())
                .log().all().extract();

        JsonPath jsonPath = response.jsonPath();
        return jsonPath.getInt("tripPlanId");
    }

    Integer 추가_여행상세계획_등록(String token, Integer tripPlanId){

        ExtractableResponse<Response> response = given()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .header(HEADER_AUTH, token)
                .body(여행_상세정보_내용_생성(tripPlanId))
                .when()
                .post("/plan/detail")
                .then()
                .assertThat()
                .statusCode(HttpStatus.OK.value())
                .log().all().extract();

        JsonPath jsonPath = response.jsonPath();
        return jsonPath.getInt("tripDetailId");
    }
}
