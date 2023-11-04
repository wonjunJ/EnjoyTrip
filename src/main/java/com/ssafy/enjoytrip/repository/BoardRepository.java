package com.ssafy.enjoytrip.repository;

import com.ssafy.enjoytrip.dto.Board;
import com.ssafy.enjoytrip.dto.FileInfo;
import org.apache.ibatis.annotations.Mapper;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

@Mapper
public interface BoardRepository {
    public void writeArticle(Board board) throws Exception;
    //public List<Board> listArticle(Map<String, String> map) throws Exception;
    public void registerFile(Board board) throws Exception;
    List<Board> listArticle(Map<String, Object> param) throws SQLException;
    public int getTotalArticleCount(Map<String, Object> param) throws SQLException;
    public Board getArticle(int articleNo) throws Exception;
    public void updateHit(int articleNo) throws Exception;
    public void modifyArticle(Board board) throws Exception;
    public void deleteArticle(int articleNo) throws Exception;
    public void deleteFile(int articleNo) throws Exception;
    public List<FileInfo> fileInfoList(int articleNo) throws Exception;
}
