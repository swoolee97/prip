package com.ssafy.prip.board.infrastructure;

import com.ssafy.prip.board.domain.Board;
import com.ssafy.prip.plan.enums.Region;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BoardRepository extends JpaRepository<Board, Long> {
    Page<Board> findBoardsByRegionAndDeletedIsFalseOrderByIdDesc(Region region, Pageable pageable);
}
