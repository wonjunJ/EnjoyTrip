package com.ssafy.enjoytrip.utils;

import com.ssafy.enjoytrip.dto.FileInfo;
import com.ssafy.enjoytrip.dto.FileManager;
import com.ssafy.enjoytrip.repository.FileStoreRepository;
import com.ssafy.enjoytrip.type.ReferenceType;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.*;

@Component
@RequiredArgsConstructor
public class FileStoreUtil {

    @Value("${file.path}")
    private String uploadPath;

    @Value("${file.path.upload-images}")
    private String uploadImagePath;

    @Value("${file.path.upload-files}")
    private String uploadFilePath;

    private final FileStoreRepository fileStoreRepository;

    public List<FileInfo> saveFiles(List<MultipartFile> files, String today, File folder) {

        List<FileInfo> fileInfos = new ArrayList<>();
        try{
            for (MultipartFile mfile : files) {
                FileInfo fileInfoDto = new FileInfo();
                String originalFileName = mfile.getOriginalFilename();
                if (originalFileName != null && !originalFileName.isEmpty()) {
                    String saveFileName = UUID.randomUUID()
                            + originalFileName.substring(originalFileName.lastIndexOf('.')); //파일 확장자를 뽑아내기 위해
                    fileInfoDto.setSaveFolder(today);
                    fileInfoDto.setOriginalFile(originalFileName);
                    fileInfoDto.setSaveFile(saveFileName);
                    //logger.debug("원본 파일 이름 : {}, 실제 저장 파일 이름 : {}", mfile.getOriginalFilename(), saveFileName);
                    mfile.transferTo(new File(folder, saveFileName)); //실제 파일을 해당 경로에 저장
                }
                fileInfos.add(fileInfoDto);
            }
        }catch(IOException e){
            throw new RuntimeException(e.getMessage());
        }

        for(FileInfo info : fileInfos){
            fileStoreRepository.storeFile(info);
        }

        return fileInfos;
    }

    public List<FileInfo> storeFiles(List<MultipartFile> files, Integer referenceId, ReferenceType referenceType){
        if(files == null || files.isEmpty()){
            return null;
        }

        String today = new SimpleDateFormat("yyMMdd").format(new Date());
        String saveFolder = uploadPath + File.separator + today;

        File folder = new File(saveFolder);
        if (!folder.exists()){
            folder.mkdirs();
        }

        List<FileInfo> fileInfos = saveFiles(files, today, folder);

        for(FileInfo fileInfo : fileInfos){
            fileStoreRepository.saveFileManagerInfo(new FileManager(referenceId, fileInfo.getFileInfoId(), referenceType));
        }

        return fileInfos;
    }

    public void deleteFiles(Integer referenceId, ReferenceType referenceType){
        Map<String, Object> fileMap = fileMap(referenceId, referenceType);
        List<FileInfo> files = fileStoreRepository.findFiles(fileMap);
        deleteFilesInDisk(files);

        fileStoreRepository.deleteFileInfo(fileMap);
    }

    private Map<String, Object> fileMap(Integer referenceId, ReferenceType referenceType){
        Map<String, Object> fileMap = new HashMap<>();
        fileMap.put("referenceId", referenceId);
        fileMap.put("referenceType", ReferenceType.getName(referenceType));
        return fileMap;
    }
    private void deleteFilesInDisk(List<FileInfo> files){
        for(FileInfo fileInfo : files) {
            File file = new File(uploadPath + File.separator + fileInfo.getSaveFolder() + File.separator + fileInfo.getSaveFile());
            file.delete();
        }
    }
}
