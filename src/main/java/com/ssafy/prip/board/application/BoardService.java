package com.ssafy.prip.board.application;

import com.ssafy.prip.board.dto.BoardInfoDto;
import com.ssafy.prip.board.dto.CreateBoardRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BoardService {
    Page<BoardInfoDto> findBoardInfosByRegion(String region, Pageable pageable);

    void createBoard(CreateBoardRequest createBoardRequest);
}
