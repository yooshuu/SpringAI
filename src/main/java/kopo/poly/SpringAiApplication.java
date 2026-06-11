package kopo.poly;

import kopo.poly.dto.NoticeDTO;
import kopo.poly.service.INoticeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Scanner;


@Slf4j
@RequiredArgsConstructor
@SpringBootApplication
public class SpringAiApplication implements CommandLineRunner {

    private final INoticeService noticeService;

    public static void main(String[] args) {
        SpringApplication.run(SpringAiApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        log.info("자바 프로그래밍 시작!!");

        NoticeDTO pDTO = new NoticeDTO(); // 게시글 등록, 수정, 삭제에 활용될 DTO
        List<NoticeDTO> rList; // DB 조회 결과를 표현

        Scanner sc = new Scanner(System.in);

        while(true) {
            System.out.println("다음을 선택하세요");
            System.out.println("공지사항 조회 : 1 / 공지사항 등록 : 2 / 공지사항 수정 : 3 / 공지사항 삭제 : 4");

           int num = sc.nextInt();

            switch (num) {
                case 1 :
                    rList = noticeService.getNoticeList();

                    rList.forEach(dto -> {
                        log.info("DB에 저장된 글번호 : " + dto.getNoticeSeq());
                        log.info("DB에 저장된 제목 : " + dto.getTitle());
                        log.info("DB에 저장된 내용 : " + dto.getContents());
                        log.info("DB에 저장된 작성자 : " + dto.getUserName());
                        log.info("DB에 저장된 등록일 : " + dto.getRegDt());
                    });

                    break;


                case 2 :
                    pDTO = new NoticeDTO();

                    System.out.print("공지사항 제목을 입력하세요. ");
                    pDTO.setTitle(sc.next());
                    System.out.print("공지사항 내용을 입력하세요. ");
                    pDTO.setContents(sc.next());
                    System.out.print("공지사항 작성자를 입력하세요. ");
                    pDTO.setUserName(sc.next());

                    rList = noticeService.insertNotice(pDTO);

                    rList.forEach(dto -> {
                        log.info("DB에 저장된 글번호 : " + dto.getNoticeSeq());
                        log.info("DB에 저장된 제목 : " + dto.getTitle());
                        log.info("DB에 저장된 내용 : " + dto.getContents());
                        log.info("DB에 저장된 작성자 : " + dto.getUserName());
                        log.info("DB에 저장된 등록일 : " + dto.getRegDt());
                    });

                    break;


                case 3 :
                    pDTO = new NoticeDTO();

                    System.out.print("수정할 글번호를 입력하세요. ");
                    pDTO.setNoticeSeq(sc.nextInt());
                    System.out.print("공지사항 제목을 입력하세요. ");
                    pDTO.setTitle(sc.next());
                    System.out.print("공지사항 내용을 입력하세요. ");
                    pDTO.setContents(sc.next());
                    System.out.print("공지사항 작성자를 입력하세요. ");
                    pDTO.setUserName(sc.next());

                    rList = noticeService.updateNotice(pDTO);

                    rList.forEach(dto -> {
                        log.info("DB에 저장된 글번호 : " + dto.getNoticeSeq());
                        log.info("DB에 저장된 제목 : " + dto.getTitle());
                        log.info("DB에 저장된 내용 : " + dto.getContents());
                        log.info("DB에 저장된 작성자 : " + dto.getUserName());
                        log.info("DB에 저장된 등록일 : " + dto.getRegDt());
                    });

                    break;

                case 4 :
                    pDTO = new NoticeDTO();

                    System.out.print("삭제할 글번호를 입력하세요. ");
                    pDTO.setNoticeSeq(sc.nextInt());

                    rList = noticeService.deleteNotice(pDTO);

                    rList.forEach(dto -> {
                        log.info("DB에 저장된 글번호 : " + dto.getNoticeSeq());
                        log.info("DB에 저장된 제목 : " + dto.getTitle());
                        log.info("DB에 저장된 내용 : " + dto.getContents());
                        log.info("DB에 저장된 작성자 : " + dto.getUserName());
                        log.info("DB에 저장된 등록일 : " + dto.getRegDt());
                    });

                    break;

            }
        }
    }
}

