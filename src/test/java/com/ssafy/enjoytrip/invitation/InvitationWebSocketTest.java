package com.ssafy.enjoytrip.invitation;

import com.ssafy.enjoytrip.ApiTest;
import com.ssafy.enjoytrip.tour_plan.TripPlanTest;
import com.ssafy.enjoytrip.user.UserLoginTest;
import com.ssafy.enjoytrip.user.UserSteps;
import io.restassured.RestAssured;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.messaging.converter.MappingJackson2MessageConverter;
import org.springframework.messaging.simp.stomp.*;
import org.springframework.web.socket.WebSocketHttpHeaders;
import org.springframework.web.socket.client.WebSocketClient;
import org.springframework.web.socket.client.standard.StandardWebSocketClient;
import org.springframework.web.socket.messaging.WebSocketStompClient;

import java.lang.reflect.Type;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

import static com.ssafy.enjoytrip.user.UserSteps.HEADER_AUTH;
import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.fail;

/**
 * @author WhalesBob
 * @since 2023-11-20
 */
public class InvitationWebSocketTest extends ApiTest {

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

    private static abstract class TestSessionHandler implements StompSessionHandler {

        private final AtomicReference<Throwable> failure;

        public TestSessionHandler(AtomicReference<Throwable> failure){
            this.failure = failure;
        }
        @Override
        public void handleException(StompSession session, StompCommand command, StompHeaders headers, byte[] payload, Throwable exception) {
            this.failure.set(exception);
        }

        @Override
        public void handleTransportError(StompSession session, Throwable exception) {
            this.failure.set(exception);
        }

        @Override
        public void handleFrame(StompHeaders headers, Object payload) {
            this.failure.set(new Exception(headers.toString()));
        }
    }
}