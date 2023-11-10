package com.ssafy.enjoytrip.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class HotPlaceRegisterRequest {

    @NotNull(message = "장소 이름은 필수 값입니다.")
    private String location;

    @NotNull(message = "위도 값은 필수 값입니다.")
    private BigDecimal latitude;

    @NotNull(message = "경도 값은 필수 값입니다.")
    private BigDecimal longitude;

    private String visitTime;

    @NotNull(message = "장소 구분은 필수 값입니다.")
    private String placeType;


    private String content;

    private List<MultipartFile> imageFiles;
}
