package com.ssafy.prip.comment.application;

import com.ssafy.prip.comment.dto.CommentResponse;
import com.ssafy.prip.comment.dto.CreateCommentRequest;
import com.ssafy.prip.comment.dto.UpdateCommentRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CommentService {
    void createComment(CreateCommentRequest createCommentRequest);

    Page<CommentResponse> getCommentsByBoard(Long boardId, Pageable pageable);

    void updateComment(Long commentId, UpdateCommentRequest updateCommentRequest);

    void deleteComment(Long commentId);
}
