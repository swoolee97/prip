package com.ssafy.prip.qna.api;

import com.ssafy.prip.qna.application.QnaService;
import com.ssafy.prip.qna.domain.Qna;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/qna")
@RequiredArgsConstructor
public class QnaController {

    private final QnaService qnaService;

    // 전체 QnA 조회
    @GetMapping
    public ResponseEntity<List<Qna>> getAllQna() {
        List<Qna> qnas = qnaService.findAll();
        qnas.forEach(qna -> System.out.println(qna.getContent()));
        return ResponseEntity.ok(qnaService.findAll());
    }

    // ID로 QnA 조회
    @GetMapping("/{id}")
    public ResponseEntity<Qna> getQnaById(@PathVariable Long id) {
        return ResponseEntity.ok(qnaService.findById(id));
    }

    // QnA 등록
    @PostMapping
    public ResponseEntity<Qna> createQna(@RequestBody Qna qna) {
        return ResponseEntity.ok(qnaService.saveQna(qna));
    }

    // QnA 수정
    @PutMapping("/{id}")
    public ResponseEntity<Qna> updateQna(@PathVariable Long id, @RequestBody Qna updatedQna) {
        return ResponseEntity.ok(qnaService.updateQna(id, updatedQna));
    }

    // QnA 삭제
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQna(@PathVariable Long id) {
        qnaService.deleteQna(id);
        return ResponseEntity.noContent().build();
    }

    // 제목으로 QnA 검색
    @GetMapping("/search")
    public ResponseEntity<List<Qna>> searchQnaByTitle(@RequestParam String keyword) {
        return ResponseEntity.ok(qnaService.searchByTitle(keyword));
    }
}
