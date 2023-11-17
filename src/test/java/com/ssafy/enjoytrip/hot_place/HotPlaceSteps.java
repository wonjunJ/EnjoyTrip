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
}
