package com.ssafy.prip.board.dto;

import com.ssafy.prip.board.domain.Board;
import com.ssafy.prip.user.domain.User;
import java.time.LocalDateTime;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class BoardInfoDto {
    private Long id;
    private Long writerId;
    private String writerNickname;
    private String title;
    private Integer likes;
    private LocalDateTime createdAt;

    public static BoardInfoDto from(Board board) {
        User writer = board.getUser();

        return BoardInfoDto.builder()
                .id(board.getId())
                .writerId(writer.getId())
                .writerNickname(writer.getNickname())
                .title(board.getTitle())
                .likes(board.getLikes())
                .createdAt(board.getCreatedAt())
                .build();
    }
}
