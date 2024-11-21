package com.ssafy.prip.qna.api;

import com.ssafy.prip.qna.application.QnaService;
import com.ssafy.prip.qna.domain.Qna;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/qna")
@RequiredArgsConstructor
public class QnaController {

    private final QnaService qnaService;

    // 전체 QnA 조회
    @GetMapping
    public ResponseEntity<List<Qna>> getAllQna() {
        System.out.println("@@@@@@@@@@@@@@@@@");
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
