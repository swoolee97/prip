package com.ssafy.prip.board.application;

import com.ssafy.prip.auth.application.UserDetailsServiceImpl;
import com.ssafy.prip.board.domain.Board;
import com.ssafy.prip.board.domain.BoardLike;
import com.ssafy.prip.board.dto.BoardDetailResponse;
import com.ssafy.prip.board.dto.BoardInfoDto;
import com.ssafy.prip.board.dto.CreateBoardRequest;
import com.ssafy.prip.board.dto.UpdateBoardRequest;
import com.ssafy.prip.board.infrastructure.BoardLikeRepository;
import com.ssafy.prip.board.infrastructure.BoardRepository;
import com.ssafy.prip.plan.enums.Region;
import com.ssafy.prip.user.domain.User;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class BoardServiceImpl implements BoardService {

    private final BoardRepository boardRepository;
    private final BoardLikeRepository boardLikeRepository;
    private final UserDetailsServiceImpl userDetailsService;

    @Override
    public Page<BoardInfoDto> findBoardInfosByRegion(String region, Pageable pageable) {
        Page<Board> boards = boardRepository.findBoardsByRegionAndDeletedIsFalseOrderByIdDesc(Region.valueOf(region),
                pageable);
        return boards.map(BoardInfoDto::from);
    }

    @Override
    public void createBoard(CreateBoardRequest createBoardRequest) {
        User user = userDetailsService.getUserByContextHolder();
        Board board = Board.builder()
                .user(user)
                .title(createBoardRequest.getTitle())
                .content(createBoardRequest.getContent())
                .region(Region.valueOf(createBoardRequest.getRegion()))
                .build();
        boardRepository.save(board);
    }

    @Transactional
    @Override
    public void toggleLike(Long id) {
        User user = userDetailsService.getUserByContextHolder();
        Board board = boardRepository.findById(id).orElseThrow();

        boardLikeRepository.findBoardLikeByBoardAndUser(board, user)
                .ifPresentOrElse(
                        (boardLike) -> {
                            boardLikeRepository.delete(boardLike);
                            board.minusLike();
                        },
                        () -> {
                            boardLikeRepository.save(BoardLike.builder()
                                    .board(board)
                                    .user(user)
                                    .build());
                            board.plusLike();
                        }
                );
    }

    @Override
    public BoardDetailResponse getBoardDetail(Long id) {
        Board board = boardRepository.findById(id).orElseThrow();
        User user;
        try {
            user = userDetailsService.getUserByContextHolder();
        } catch (ClassCastException e) {
            return BoardDetailResponse.from(board, false, false);
        }

        return BoardDetailResponse.from(board, board.getUser().equals(user),
                boardLikeRepository.findBoardLikeByBoardAndUser(board, user).isPresent());
    }

    @Transactional
    @Override
    public void updateBoardDetail(Long id, UpdateBoardRequest updateBoardRequest) {
        Board board = boardRepository.findById(id).orElseThrow();
        board.update(updateBoardRequest.getTitle(), updateBoardRequest.getContent());
    }

    @Override
    @Transactional
    public void deleteBoard(Long id) {
        Board board = boardRepository.findById(id).orElseThrow();
        board.delete();
    }


}
