package kopo.poly.service.impl;

import kopo.poly.dto.NoticeDTO;
import kopo.poly.mapper.INoticeMapper;
import kopo.poly.service.INoticeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Slf4j
@RequiredArgsConstructor
@Service
public class NoticeService implements INoticeService {

    private final INoticeMapper noticeMapper; // 오라클 DB와 연결된 Mapper


    @Override
    public List<NoticeDTO> getNoticeList() throws Exception {

        // 현재 실행 중인 클래스명을 로그에 출력하기 위해 저장
        String className = this.getClass().getName();
        log.info("{}.getNotice Start!", className);

        List<NoticeDTO> rList = Optional.ofNullable(
                noticeMapper.getNoticeList()
        ).orElseGet(ArrayList::new);

        log.info("{}.getNotice End!", className);

        return rList;

    }


    @Override
    public List<NoticeDTO> insertNotice(NoticeDTO pDTO) throws Exception {

        String className = this.getClass().getName();
        log.info("{}.insertNotice Start!", className);

        noticeMapper.insertNotice(pDTO);

        log.info("{}.insertNotice End!", className);

        return noticeMapper.getNoticeList();

    }


    @Override
    public List<NoticeDTO> updateNotice(NoticeDTO pDTO) throws Exception {

        String className = this.getClass().getName();
        log.info("{}.updateNotice Start!", className);

        Optional<NoticeDTO> res = Optional.ofNullable(
                noticeMapper.getNotice(pDTO)
        );

        if (res.isPresent()) {

            noticeMapper.updateNotice(pDTO);

            log.info("{}게시글이 수정되었습니다.", pDTO.getNoticeSeq());
        } else {

            log.warn("수정 실패 - 존재하지 않는 글번호입니다.{}", pDTO.getNoticeSeq());
        }


        List<NoticeDTO> rList = Optional.ofNullable(
                noticeMapper.getNoticeList()
        ).orElseGet(ArrayList::new);

        log.info("{}.updateNotice End!", className);

        return rList;

    }


    @Override
    public List<NoticeDTO> deleteNotice(NoticeDTO pDTO) throws Exception {

        String className = this.getClass().getName();
        log.info("{}.deleteNotice Start!", className);

        Optional<NoticeDTO> res = Optional.ofNullable(
                noticeMapper.getNotice(pDTO)
        );

        if (res.isPresent()) {

            noticeMapper.deleteNotice(pDTO);

            log.info("{}게시글이 삭제되었습니다.", pDTO.getNoticeSeq());
        } else {

            log.warn("삭제 실패 - 존재하지 않는 글번호입니다.{}", pDTO.getNoticeSeq());
        }

        List<NoticeDTO> rList = Optional.ofNullable(
                noticeMapper.getNoticeList()
        ).orElseGet(ArrayList::new);

        log.info("{}.deleteNotice End!", className);

        return rList;
    }
}