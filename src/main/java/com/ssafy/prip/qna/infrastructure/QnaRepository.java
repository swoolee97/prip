package com.ssafy.prip.qna.infrastructure;

import com.ssafy.prip.qna.domain.Qna;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QnaRepository extends JpaRepository<Qna, Long> {
    // 제목 검색 메서드
    List<Qna> findByTitleContaining(String keyword);
}
