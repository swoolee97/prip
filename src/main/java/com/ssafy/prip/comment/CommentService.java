package com.ssafy.prip.comment;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CommentService {
    void createComment(CreateCommentRequest createCommentRequest);

    Page<CommentResponse> getCommentsByBoard(Long boardId, Pageable pageable);
}
