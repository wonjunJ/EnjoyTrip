package com.ssafy.enjoytrip.repository;

import com.ssafy.enjoytrip.dto.FileInfo;
import com.ssafy.enjoytrip.dto.FileManager;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface FileStoreRepository {
    int storeFile(FileInfo fileInfo);
    int saveFileManagerInfo(FileManager fileManager);
}
