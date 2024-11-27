package com.ssafy.prip.qna.dto;

import com.ssafy.prip.qna.domain.Qna;
import java.util.List;
import lombok.Getter;

@Getter
public class QnaListResponse {
    List<Qna> qnas;
}
