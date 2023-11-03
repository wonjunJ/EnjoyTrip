package com.ssafy.enjoytrip.service;

import com.ssafy.enjoytrip.dto.Board;
import com.ssafy.enjoytrip.repository.BoardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
@Service
public class BoardService {

    private BoardRepository boardRepository;
    @Autowired
    public BoardService(BoardRepository boardRepository){
        this.boardRepository = boardRepository;
    }

    public void writeArticle(Board boardDto) throws Exception {

    }

    public List<Board> listArticle(Map<String, String> map) throws Exception {
        return null;
    }

    public Board getArticle(int articleNo) throws Exception {
        return null;
    }

    public void updateHit(int articleNo) throws Exception {

    }

    public void modifyArticle(Board boardDto) throws Exception {

    }

    public void deleteArticle(int articleNo, String path) throws Exception {

    }
}
