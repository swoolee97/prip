package com.ssafy.prip.comment.infrastructure;

import com.ssafy.prip.board.domain.Board;
import com.ssafy.prip.comment.entity.Comment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {
    Page<Comment> findCommentsByBoardAndDeletedIsFalseOrderByIdDesc(Board board, Pageable pageable);
}
