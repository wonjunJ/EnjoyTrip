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

    private WebSocketStompClient stompClient;

    private final WebSocketHttpHeaders headers = new WebSocketHttpHeaders();

    @BeforeEach
    void setup(){
        WebSocketClient webSocketClient = new StandardWebSocketClient();
        this.stompClient = new WebSocketStompClient(webSocketClient);
        this.stompClient.setMessageConverter(new MappingJackson2MessageConverter());
    }

    @Test
    void 메세지_받기_성공_200() throws Exception{

        String token = UserLoginTest.로그인_토큰요청();
        Integer tripPlanId = TripPlanTest.최초_여행계획_등록(token);


        final CountDownLatch latch = new CountDownLatch(1);
        final AtomicReference<Throwable> failure = new AtomicReference<>();

        StompSessionHandler handler = new TestSessionHandler(failure) {
            @Override
            public Type getPayloadType(StompHeaders headers) {
                return String.class;
            }

            @Override
            public void afterConnected(StompSession session, StompHeaders connectedHeaders) {
                System.out.println("연결 성공!");
                session.subscribe("/webSocket/alarm/invite-to/" + UserSteps.TARGET_USER_ID, new StompFrameHandler() {
                    @Override
                    public Type getPayloadType(StompHeaders headers) {
                        return String.class;
                    }

                    @Override
                    public void handleFrame(StompHeaders headers, Object payload) {
                        String value = (String)payload;

                        try{
                            assertThat(value).isEqualTo("asdf");
                        }catch(Throwable t){
                            failure.set(t);
                        }finally{
                            session.disconnect();
                            latch.countDown();
                        }
                    }
                });

                try{
                    sendByRestAssured(token, tripPlanId);
                }catch(Throwable t){
                    failure.set(t);
                    latch.countDown();
                }
            }
        };

        this.stompClient.connect("ws://localhost:{port}/enjoytrip-socket", this.headers, handler, this.port);

        if(latch.await(2, TimeUnit.MINUTES)){
            if(failure.get() != null){
                throw new AssertionError("", failure.get());
            }
        }else{
            fail("not received");
        }
    }

    private void sendByRestAssured(String token, Integer planId){
        given()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .header(HEADER_AUTH, token)
                .body(InvitationSteps.초대_생성(planId))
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