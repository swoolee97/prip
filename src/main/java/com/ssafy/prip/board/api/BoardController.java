package com.ssafy.prip.board.api;

import com.ssafy.prip.board.application.BoardService;
import com.ssafy.prip.board.dto.BoardInfoDto;
import com.ssafy.prip.board.dto.CreateBoardRequest;
import com.ssafy.prip.global.dto.BaseResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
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

}
