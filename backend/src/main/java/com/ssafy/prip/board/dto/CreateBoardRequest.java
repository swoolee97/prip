package com.ssafy.prip.board.dto;

import lombok.Getter;

@Getter
public class CreateBoardRequest {
    private String title;
    private String content;
    private String region;
}
