package com.ssafy.enjoytrip.comment;

import com.ssafy.enjoytrip.ApiTest;
import com.ssafy.enjoytrip.dto.Comment;
import com.ssafy.enjoytrip.dto.request.UserLoginRequest;
import com.ssafy.enjoytrip.dto.response.CommentResponse;
import com.ssafy.enjoytrip.repository.CommentRepository;
import com.ssafy.enjoytrip.user.UserSteps;
import io.restassured.path.json.JsonPath;
import io.restassured.response.ExtractableResponse;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;

import java.util.List;

import static com.ssafy.enjoytrip.board.BoardTest.Board_글쓰기;
import static com.ssafy.enjoytrip.comment.CommentSteps.*;
import static com.ssafy.enjoytrip.user.UserSteps.HEADER_AUTH;
import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;

public class CommentTest extends ApiTest {

    @Autowired
    private CommentRepository commentRepository;

    @Test
    void board_댓글_작성하기_성공_200(){
        String token = 로그인_토큰요청();
        Integer boardId = Board_글쓰기(token);

        ExtractableResponse<Response> response = given()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .header(HEADER_AUTH, token)
                .body(댓글_작성_정보_생성(boardId))
                .when()
                .post("/comment")
                .then()
                .assertThat()
                .statusCode(HttpStatus.OK.value())
                .log().all().extract();

        JsonPath jsonPath = response.jsonPath();
        Integer commentId = jsonPath.getInt("commentId");

        List<CommentResponse> commentList = commentRepository.getCommentOfArticle(boardId);
        assertThat(commentList.size()).isGreaterThan(0);
        assertThat(commentList.get(commentList.size() - 1).getCommentId()).isEqualTo(commentId);
    }

    @Test
    void board_댓글_가져오기_성공_200(){
        String token = 로그인_토큰요청();
        Integer boardId = Board_글쓰기(token);
        댓글_작성하기(token, boardId);

        ExtractableResponse<Response> response = given()
                .param("articleNo", boardId)
                .when()
                .get("/comment")
                .then()
                .assertThat()
                .statusCode(HttpStatus.OK.value())
                .log().all().extract();

        JsonPath jsonPath = response.jsonPath();
        List<CommentResponse> commentListFromResponse = jsonPath.getList("", CommentResponse.class);

        List<CommentResponse> commentListFromRepository = commentRepository.getCommentOfArticle(boardId);

        assertThat(commentListFromRepository.containsAll(commentListFromResponse)).isTrue();
        assertThat(commentListFromResponse.containsAll(commentListFromRepository)).isTrue();
    }

    @Test
    void board_댓글_수정하기_성공_200(){
        String token = 로그인_토큰요청();
        Integer boardId = Board_글쓰기(token);
        Integer commentId = 댓글_작성하기(token, boardId);

        ExtractableResponse<Response> response = given()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .header(HEADER_AUTH, token)
                .body(댓글_수정_정보_생성(commentId, boardId))
                .when()
                .patch("/comment")
                .then()
                .assertThat()
                .statusCode(HttpStatus.OK.value())
                .log().all().extract();

        JsonPath jsonPath = response.jsonPath();
        String changedContent = jsonPath.getString("content");

        assertThat(changedContent).isEqualTo(CommentSteps.modifiedContent);

        Comment targetComment = commentRepository.getOneComment(commentId);
        assertThat(targetComment.getContent()).isEqualTo(CommentSteps.modifiedContent);
    }

    @Test
    void board_자신댓글_삭제하기_성공_200(){
        String token = 로그인_토큰요청();
        Integer boardId = Board_글쓰기(token);
        Integer commentId = 댓글_작성하기(token, boardId);

        given()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .header(HEADER_AUTH, token)
                .body(댓글_삭제_정보_생성(commentId, boardId))
                .when()
                .delete("/comment")
                .then()
                .assertThat()
                .statusCode(HttpStatus.OK.value())
                .log().all().extract();

        assertThat(commentRepository.existComment(commentId)).isEqualTo(0);
    }

    Integer 댓글_작성하기(String token , Integer boardId){
        ExtractableResponse<Response> response = given()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .header(HEADER_AUTH, token)
                .body(댓글_작성_정보_생성(boardId))
                .when()
                .post("/comment")
                .then()
                .assertThat()
                .statusCode(HttpStatus.OK.value())
                .log().all().extract();

        JsonPath jsonPath = response.jsonPath();
        return jsonPath.getInt("commentId");
    }

    Integer board_작성_이후_아이디_가져오기(String token){
        /**TODO : board 마무리되는대로 이 부분 가져와서 작업하기*/
        return 1;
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
