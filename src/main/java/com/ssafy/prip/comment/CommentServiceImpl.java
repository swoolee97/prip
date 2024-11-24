package com.ssafy.prip.comment;

import com.ssafy.prip.auth.application.UserDetailsServiceImpl;
import com.ssafy.prip.board.domain.Board;
import com.ssafy.prip.board.infrastructure.BoardRepository;
import com.ssafy.prip.user.domain.User;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {

    private final BoardRepository boardRepository;
    private final CommentRepository commentRepository;
    private final UserDetailsServiceImpl userDetailsService;

    @Override
    public void createComment(CreateCommentRequest createCommentRequest) {
        Board board = boardRepository.findById(createCommentRequest.getBoardId()).orElseThrow();
        User user = userDetailsService.getMemberByContextHolder();
        Comment comment = Comment.builder()
                .user(user)
                .board(board)
                .content(createCommentRequest.getContent())
                .build();
        commentRepository.save(comment);
    }

    @Override
    public Page<CommentResponse> getCommentsByBoard(Long boardId, Pageable pageable) {
        Board board = boardRepository.findById(boardId).orElseThrow();
        return commentRepository.findCommentsByBoardAndDeletedIsFalseOrderByIdDesc(board, pageable)
                .map(CommentResponse::from);
    }
}
