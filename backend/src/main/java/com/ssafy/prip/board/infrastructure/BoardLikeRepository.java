package com.ssafy.prip.board.infrastructure;

import com.ssafy.prip.board.domain.Board;
import com.ssafy.prip.board.domain.BoardLike;
import com.ssafy.prip.user.domain.User;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BoardLikeRepository extends JpaRepository<BoardLike, Long> {
    Optional<BoardLike> findBoardLikeByBoardAndUser(Board board, User user);
}
