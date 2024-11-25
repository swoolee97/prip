package com.ssafy.prip.comment.dto;

import com.ssafy.prip.comment.entity.Comment;
import com.ssafy.prip.user.domain.User;
import java.time.LocalDateTime;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder(access = AccessLevel.PRIVATE)
public class CommentResponse {
    private Long id;
    private Long writerId;
    private String content;
    private String writerNickname;
    private LocalDateTime createdAt;
    private LocalDateTime lastModifiedAt;

    public static CommentResponse from(Comment comment) {
        User writer = comment.getUser();
        return CommentResponse.builder()
                .id(comment.getId())
                .writerId(writer.getId())
                .content(comment.getContent())
                .writerNickname(writer.getNickname())
                .createdAt(comment.getCreatedAt())
                .lastModifiedAt(comment.getLastModifiedAt())
                .build();
    }

}
