package com.ssafy.enjoytrip.repository;

import com.ssafy.enjoytrip.dto.FileInfo;
import com.ssafy.enjoytrip.dto.FileManager;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface FileStoreRepository {
    int storeFile(FileInfo fileInfo);
    int saveFileManagerInfo(FileManager fileManager);

    List<FileInfo> findFiles(Map<String, Object> fileMap);

    int deleteFileInfo(Map<String, Object> fileMap);
}
