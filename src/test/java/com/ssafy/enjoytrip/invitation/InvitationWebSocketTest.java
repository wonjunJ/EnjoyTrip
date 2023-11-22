package com.ssafy.enjoytrip.invitation;

import com.ssafy.enjoytrip.ApiTest;
import com.ssafy.enjoytrip.dto.TripPlan;
import com.ssafy.enjoytrip.dto.User;
import com.ssafy.enjoytrip.repository.TripPlanRepository;
import com.ssafy.enjoytrip.repository.UserRepository;
import com.ssafy.enjoytrip.tour_plan.TripPlanTest;
import com.ssafy.enjoytrip.user.UserLoginTest;
import com.ssafy.enjoytrip.user.UserSteps;
import io.restassured.path.json.JsonPath;
import io.restassured.response.ExtractableResponse;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.messaging.simp.SimpMessageSendingOperations;
import org.springframework.messaging.simp.annotation.support.SimpAnnotationMethodMessageHandler;
import org.springframework.web.socket.config.WebSocketMessageBrokerStats;

import java.util.List;

import static com.ssafy.enjoytrip.user.UserSteps.HEADER_AUTH;
import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

/**
 * @author WhalesBob
 * @since 2023-11-20
 */
public class InvitationWebSocketTest extends ApiTest {

    @Autowired
    private TripPlanRepository tripPlanRepository;

    @Autowired
    private UserRepository userRepository;

    @Test
    void 메세지_받기_성공_200() {

        String token = UserLoginTest.로그인_토큰요청();
        Integer tripPlanId = TripPlanTest.최초_여행계획_등록(token);

        given()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .header(HEADER_AUTH, token)
                .body(InvitationSteps.초대_생성(tripPlanId))
                .when()
                .post("/invite/post")
                .then()
                .assertThat()
                .statusCode(HttpStatus.OK.value())
                .log().all().extract();
    }

    @Test
    void 초대_수락_성공_200(){
        String token = UserLoginTest.로그인_토큰요청();
        Integer tripPlanId = TripPlanTest.최초_여행계획_등록(token);
        초대_메세지_보내기(token, tripPlanId);

        String oppositeToken = UserLoginTest.로그인_상대방_요청();

        given()
                .header(HEADER_AUTH, oppositeToken)
                .pathParams("tripPlanId", tripPlanId)
                .when()
                .post("/invite/enroll/{tripPlanId}")
                .then()
                .assertThat()
                .statusCode(HttpStatus.OK.value())
                .log().all().extract();

        User oppositeUser = userRepository.findByUserId(UserSteps.TARGET_USER_ID);
        List<TripPlan> oppositeUserPlan = tripPlanRepository.getUsersPlan(oppositeUser);
        TripPlan targetPlan = tripPlanRepository.findTripPlanById(tripPlanId);

        assertThat(oppositeUserPlan.contains(targetPlan)).isTrue();
    }

    Integer 초대_메세지_보내기(String token, Integer tripPlanId){
        ExtractableResponse<Response> response = given()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .header(HEADER_AUTH, token)
                .body(InvitationSteps.초대_생성(tripPlanId))
                .when()
                .post("/invite/post")
                .then()
                .assertThat()
                .statusCode(HttpStatus.OK.value())
                .log().all().extract();

        JsonPath jsonPath = response.jsonPath();
        return jsonPath.getInt("inviteId");
    }
}