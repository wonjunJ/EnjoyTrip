package com.ssafy.enjoytrip.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Paging {
    public static int LIST_SIZE = 10; //한 페이지에 보여줄 리스트의 크기

    private int startPg; //시작 페이지 번호
    private int endPg; //끝 페이지 번호
    private int totalPg; //전체 페이지 수
    private boolean isNext; //다음 페이지 리스트가 있나
    private boolean isBefore; //이전 페이지 리스트가 있나
}
