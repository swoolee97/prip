package com.ssafy.prip.comment.dto;

import lombok.Getter;

@Getter
public class CreateCommentRequest {
    private Long boardId;
    private String content;
}
