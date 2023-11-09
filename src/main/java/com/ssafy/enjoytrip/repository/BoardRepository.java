package com.ssafy.enjoytrip.repository;

import com.ssafy.enjoytrip.dto.Board;
import com.ssafy.enjoytrip.dto.FileInfo;
import org.apache.ibatis.annotations.Mapper;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

@Mapper
public interface BoardRepository {
    public void writeArticle(Board board);
    //public List<Board> listArticle(Map<String, String> map) throws Exception;
    public void registerFile(Board board);
    List<Board> listArticle(Map<String, Object> param);
    public int getTotalArticleCount(Map<String, Object> param);
    public Board getArticle(int articleNo);
    public void updateHit(int articleNo);
    public String getBoardWriter(int articleNo);
    public void modifyArticle(Board board);
    public void deleteArticle(int articleNo) ;
    public void deleteFile(int articleNo);
    public List<FileInfo> fileInfoList(int articleNo);
}
