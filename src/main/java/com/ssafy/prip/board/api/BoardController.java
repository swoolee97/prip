package com.ssafy.prip.board.api;

import com.ssafy.prip.board.application.BoardService;
import com.ssafy.prip.board.dto.BoardDetailResponse;
import com.ssafy.prip.board.dto.BoardInfoDto;
import com.ssafy.prip.board.dto.BoardLikeRequest;
import com.ssafy.prip.board.dto.CreateBoardRequest;
import com.ssafy.prip.board.dto.UpdateBoardRequest;
import com.ssafy.prip.global.dto.BaseResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/board")
public class BoardController {

    private final BoardService boardService;

    @GetMapping
    public ResponseEntity<Page<BoardInfoDto>> getBoardsByRegion(@RequestParam String region, Pageable pageable) {
        return ResponseEntity.ok(boardService.findBoardInfosByRegion(region, pageable));
    }

    @PostMapping
    public ResponseEntity<BaseResponse> createBoard(@RequestBody CreateBoardRequest createBoardRequest) {
        boardService.createBoard(createBoardRequest);
        return ResponseEntity.ok(BaseResponse.builder()
                .message("글 등록 성공")
                .build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BoardDetailResponse> getBoardDetail(@PathVariable Long id) {
        return ResponseEntity.ok(boardService.getBoardDetail(id));
    }

    @PostMapping("/{id}/like")
    public ResponseEntity<Void> likeBoard(@RequestBody BoardLikeRequest boardLikeRequest) {
        boardService.toggleLike(boardLikeRequest.getId());
        return ResponseEntity.ok().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Void> updateBoardDetail(@PathVariable Long id,
                                                  @RequestBody UpdateBoardRequest updateBoardRequest) {
        boardService.updateBoardDetail(id, updateBoardRequest);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBoardDetail(@PathVariable Long id) {
        boardService.deleteBoard(id);
        return ResponseEntity.ok().build();
    }

}
