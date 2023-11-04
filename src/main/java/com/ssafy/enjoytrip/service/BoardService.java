package com.ssafy.enjoytrip.service;

import com.ssafy.enjoytrip.dto.Board;
import com.ssafy.enjoytrip.dto.FileInfo;
import com.ssafy.enjoytrip.repository.BoardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.File;
import java.util.List;
import java.util.Map;
@Service
public class BoardService {

    private BoardRepository boardRepository;
    @Autowired
    public BoardService(BoardRepository boardRepository){
        this.boardRepository = boardRepository;
    }

    @Transactional
    public void writeArticle(Board boardDto) throws Exception {
        boardRepository.writeArticle(boardDto);
        List<FileInfo> files = boardDto.getFileInfos();
        if(files != null && !files.isEmpty()){
            boardRepository.registerFile(boardDto);
        }
    }

    public List<Board> listArticle(Map<String, String> map) throws Exception { //페이징 처리하기
        return null;
    }

    public Board getArticle(int articleNo) throws Exception {
        return boardRepository.getArticle(articleNo);
    }

    public void updateHit(int articleNo) throws Exception {
        boardRepository.updateHit(articleNo);
    }

    public void modifyArticle(Board boardDto) throws Exception {
        boardRepository.modifyArticle(boardDto);
    }

    @Transactional
    public void deleteArticle(int articleNo, String path) throws Exception {
        List<FileInfo> filelist = boardRepository.fileInfoList(articleNo);
        boardRepository.deleteFile(articleNo);
        boardRepository.deleteArticle(articleNo);
        //서버에 저장된 파일 삭제
        for(FileInfo fileInfo : filelist) {
            File file = new File(path + File.separator + fileInfo.getSave_folder() + File.separator + fileInfo.getSave_file());
            file.delete();
        }
    }
}
