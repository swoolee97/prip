package com.ssafy.prip.comment;

import lombok.Getter;

@Getter
public class CreateCommentRequest {
    private Long boardId;
    private String content;
}
