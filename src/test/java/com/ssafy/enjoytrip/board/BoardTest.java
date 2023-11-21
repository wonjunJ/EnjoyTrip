package com.ssafy.enjoytrip.board;

import com.ssafy.enjoytrip.ApiTest;
import com.ssafy.enjoytrip.common.CommonSteps;
import io.restassured.path.json.JsonPath;
import io.restassured.response.ExtractableResponse;
import io.restassured.response.Response;
import io.restassured.specification.MultiPartSpecification;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;

import java.util.List;

import static com.ssafy.enjoytrip.board.BoardSteps.content;
import static com.ssafy.enjoytrip.board.BoardSteps.subject;
import static com.ssafy.enjoytrip.common.CommonSteps.multipartText;
import static com.ssafy.enjoytrip.user.UserLoginTest.로그인_토큰요청;
import static com.ssafy.enjoytrip.user.UserSteps.HEADER_AUTH;
import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;

public class BoardTest extends ApiTest {

    @Test
    void Board_글쓰기_성공_200(){
        String token = 로그인_토큰요청();

        RequestSpecification request = given()
                .contentType(MediaType.MULTIPART_FORM_DATA_VALUE)
                .header(HEADER_AUTH, token)
                .multiPart(multipartText("subject", subject))
                .multiPart(multipartText("content", content));

        List<MultiPartSpecification> 이미지_파일정보 = CommonSteps.이미지_파일정보_생성("upfile");

        for(MultiPartSpecification spec : 이미지_파일정보){
            request = request.multiPart(spec);
        }

        ExtractableResponse<Response> response = request.when()
                .post("/board/write")
                .then()
                .assertThat()
                .statusCode(HttpStatus.OK.value())
                .log().all().extract();

        JsonPath jsonPath = response.jsonPath();
        assertThat(jsonPath.getString("subject")).isEqualTo(subject);
        assertThat(jsonPath.getString("content")).isEqualTo(content);
    }

    @Test
    void Board_글쓰기_제목누락_400(){
        String token = 로그인_토큰요청();

        given()
                .contentType(MediaType.MULTIPART_FORM_DATA_VALUE)
                .header(HEADER_AUTH, token)
                .multiPart(multipartText("content", content))
                .when()
                .post("/board/write")
                .then()
                .assertThat()
                .statusCode(HttpStatus.BAD_REQUEST.value())
                .log().all().extract();

    }

    public static Integer Board_글쓰기(String token){
        ExtractableResponse<Response> response = given()
                .contentType(MediaType.MULTIPART_FORM_DATA_VALUE)
                .header(HEADER_AUTH, token)
                .multiPart(multipartText("subject", subject))
                .multiPart(multipartText("content", content))
                .when()
                .post("/board/write")
                .then()
                .assertThat()
                .statusCode(HttpStatus.OK.value())
                .log().all().extract();

        JsonPath jsonPath = response.jsonPath();
        return jsonPath.getInt("article_no");
    }
}
