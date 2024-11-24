package com.ssafy.prip.comment;

import com.ssafy.prip.board.domain.Board;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {
    Page<Comment> findCommentsByBoardAndDeletedIsFalseOrderByIdDesc(Board board, Pageable pageable);
}
