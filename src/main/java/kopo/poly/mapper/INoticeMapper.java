package kopo.poly.mapper;


import kopo.poly.dto.NoticeDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


@Mapper
public interface INoticeMapper {


    /**
     * 게시판 글 전체 조회 쿼리
     */

    List<NoticeDTO> getNoticeList() throws Exception;

    /**
     * 글번호를 기준으로 게시글 1개 조회하기 쿼리
     */

    NoticeDTO getNotice(NoticeDTO pDTO) throws Exception;

    /**
     * 게시판 글 등록 쿼리
     */

    void insertNotice(NoticeDTO pDTO) throws Exception;


    /**
     * 게시글 수정 쿼리
     */

    void updateNotice(NoticeDTO pDTO) throws Exception;

    /**
     * 게시글 삭제 쿼리
     */

    void deleteNotice(NoticeDTO pDTO) throws Exception;

}
