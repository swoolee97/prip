package com.ssafy.prip.qna.application;

import com.ssafy.prip.qna.domain.Qna;
import com.ssafy.prip.qna.infrastructure.QnaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
@Service
@RequiredArgsConstructor
public class QnaService {

    private final QnaRepository qnaRepository;

    public List<Qna> findAll() {
        return qnaRepository.findAll();
    }

    public Qna findById(Long id) {
        return qnaRepository.findById(id).orElseThrow(() -> new RuntimeException("QnA not found"));
    }

    public Qna saveQna(Qna qna) {
        qna.setCreatedAt(LocalDateTime.now());
        return qnaRepository.save(qna);
    }

    public Qna updateQna(Long id, Qna updatedQna) {
        Qna existingQna = findById(id);
        existingQna.setTitle(updatedQna.getTitle());
        existingQna.setContent(updatedQna.getContent());
        existingQna.setUserId(updatedQna.getUserId());
        return qnaRepository.save(existingQna);
    }

    public void deleteQna(Long id) {
        qnaRepository.deleteById(id);
    }

    public List<Qna> searchByTitle(String keyword) {
        return qnaRepository.findByTitleContaining(keyword);
    }
}

