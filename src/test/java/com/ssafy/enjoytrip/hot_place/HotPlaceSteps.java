package com.ssafy.enjoytrip.hot_place;

import io.restassured.builder.MultiPartSpecBuilder;
import io.restassured.specification.MultiPartSpecification;
import org.apache.commons.fileupload.disk.DiskFileItem;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.commons.CommonsMultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.*;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.List;

public class HotPlaceSteps {

    static final String location = "문학야구장";
    static final BigDecimal latitude = BigDecimal.valueOf(37.436734);
    static final BigDecimal longitude = BigDecimal.valueOf(126.690554);
    static final String visitTime = "2022-09-03";
    static final String placeType = "행사/공연/축제";
    static final String content = "문학야구장!! " +
            "시야가 탁 트이고 여러가지 간식도 챙겨먹을 수 있는 곳. 주변에 인천바다와도 가까워서" +
            "하루 코스로 좋을 것 같아요.";

    static final String imageFileControlName = "imageFiles";

    public static List<MultiPartSpecification> 핫플레이스_이미지_파일정보_생성(){
        try{
            String fileFullName = "image.png";
            File file = new File(System.getProperty("java.io.tmpdir"), fileFullName);

            BufferedImage image = new BufferedImage(200,200, BufferedImage.TYPE_INT_ARGB);
            ImageIO.write(image,"png",file);

            return createMultipartFileList(file);
        }catch(IOException e){
            e.printStackTrace();
            return null;
        }
    }

    private static List<MultiPartSpecification> createMultipartFileList(File file) throws IOException {
        DiskFileItem fileItem = new DiskFileItem("file", "application/octet-stream", false, file.getName(), (int) file.length() , file.getParentFile());
        fileItem.getOutputStream().write(Files.readAllBytes(file.toPath()));

        List<MultipartFile> multipartFiles = Arrays.asList(new CommonsMultipartFile(fileItem));
        MultiPartSpecification[] specifications = new MultiPartSpecification[multipartFiles.size()];
        for(int i = 0; i < multipartFiles.size(); i++){
            MultipartFile multipartFile = multipartFiles.get(i);
            specifications[i] = new MultiPartSpecBuilder(multipartFile.getBytes())
                    .controlName(imageFileControlName)
                    .fileName(multipartFile.getOriginalFilename())
                    .mimeType(multipartFile.getContentType())
                    .build();
        }
        return Arrays.asList(specifications);
    }
}
