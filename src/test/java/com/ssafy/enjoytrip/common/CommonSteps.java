package com.ssafy.enjoytrip.common;

import io.restassured.builder.MultiPartSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.MultiPartSpecification;
import org.apache.commons.fileupload.disk.DiskFileItem;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.commons.CommonsMultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.List;

public class CommonSteps {
    static final String imageFileControlName = "imageFiles";

    public static MultiPartSpecification multipartText(String controlName, String text){
        return new MultiPartSpecBuilder(text)
                .controlName(controlName)
                .mimeType(String.valueOf(ContentType.TEXT))
                .charset(StandardCharsets.UTF_8)
                .build();
    }

    public static List<MultiPartSpecification> 이미지_파일정보_생성(String imageFileControlName){
        try{
            String fileFullName = "image.png";
            File file = new File(System.getProperty("java.io.tmpdir"), fileFullName);

            BufferedImage image = new BufferedImage(200,200, BufferedImage.TYPE_INT_ARGB);
            ImageIO.write(image,"png",file);

            return createMultipartFileList(file, imageFileControlName);
        }catch(IOException e){
            e.printStackTrace();
            return null;
        }
    }

    private static List<MultiPartSpecification> createMultipartFileList(File file, String imageFileControlName) throws IOException {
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
