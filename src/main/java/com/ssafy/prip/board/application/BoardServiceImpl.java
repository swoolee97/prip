package com.ssafy.prip.board.application;

import com.ssafy.prip.auth.application.UserDetailsServiceImpl;
import com.ssafy.prip.board.domain.Board;
import com.ssafy.prip.board.dto.BoardInfoDto;
import com.ssafy.prip.board.dto.CreateBoardRequest;
import com.ssafy.prip.board.infrastructure.BoardRepository;
import com.ssafy.prip.plan.enums.Region;
import com.ssafy.prip.user.domain.User;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BoardServiceImpl implements BoardService {

    private final BoardRepository boardRepository;
    private final UserDetailsServiceImpl userDetailsService;

    @Override
    public Page<BoardInfoDto> findBoardInfosByRegion(String region, Pageable pageable) {
        Page<Board> boards = boardRepository.findBoardsByRegionAndDeletedIsFalse(Region.valueOf(region), pageable);
        return boards.map(BoardInfoDto::from);
    }

    @Override
    public void createBoard(CreateBoardRequest createBoardRequest) {
        User user = userDetailsService.getMemberByContextHolder();
        Board board = Board.builder()
                .user(user)
                .title(createBoardRequest.getTitle())
                .content(createBoardRequest.getContent())
                .region(Region.valueOf(createBoardRequest.getRegion()))
                .build();
        boardRepository.save(board);
    }
}
