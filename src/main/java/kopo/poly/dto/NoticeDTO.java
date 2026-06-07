package kopo.poly.dto;

import lombok.Getter;
import lombok.Setter;


@Setter
@Getter
public class NoticeDTO {

    private int noticeSeq; // 글번호
    private String title; // 제목
    private String contents; // 내용
    private String userName; // 작성자
    private String regDt; // 등록일

}
