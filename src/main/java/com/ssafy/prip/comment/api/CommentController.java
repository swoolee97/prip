package com.ssafy.prip.comment.api;

import com.ssafy.prip.comment.application.CommentService;
import com.ssafy.prip.comment.dto.CommentResponse;
import com.ssafy.prip.comment.dto.CreateCommentRequest;
import com.ssafy.prip.comment.dto.UpdateCommentRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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
@RequiredArgsConstructor
@RequestMapping("/api/comment")
public class CommentController {

    private final CommentService commentService;

    @PostMapping
    public void createComment(@RequestBody CreateCommentRequest createCommentRequest) {
        commentService.createComment(createCommentRequest);
    }

    @GetMapping
    public ResponseEntity<Page<CommentResponse>> getCommentsByBoard(@RequestParam(name = "boardId") Long boardId,
                                                                    Pageable pageable) {
        return ResponseEntity.ok(commentService.getCommentsByBoard(boardId, pageable));
    }

    @PutMapping("/{commentId}")
    public ResponseEntity<Void> updateComment(@PathVariable Long commentId,
                                              @RequestBody UpdateCommentRequest updateCommentRequest) {
        commentService.updateComment(commentId, updateCommentRequest);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{commentId}")
    public ResponseEntity<Void> deleteComment(@PathVariable Long commentId) {
        commentService.deleteComment(commentId);
        return ResponseEntity.ok().build();
    }
}
