package com.ssafy.prip.board.dto;

import com.ssafy.prip.board.domain.Board;
import com.ssafy.prip.user.domain.User;
import java.time.LocalDateTime;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder(access = AccessLevel.PRIVATE)
public class BoardDetailResponse {
    private Long id;
    private String title;
    private String content;
    private String writerNickname;
    private Boolean liked;
    private Integer likes;
    private LocalDateTime createdAt;
    private LocalDateTime lastModifiedAt;
    private Boolean isWriter;

    public static BoardDetailResponse from(Board board, Boolean isWriter, Boolean liked) {
        User user = board.getUser();
        String nickname = user.getNickname();
        if (user.isDeleted()) {
            nickname = "탈퇴한 회원";
        }
        return BoardDetailResponse.builder()
                .id(board.getId())
                .title(board.getTitle())
                .content(board.getContent())
                .writerNickname(nickname)
                .liked(liked)
                .likes(board.getLikes())
                .createdAt(board.getCreatedAt())
                .lastModifiedAt(board.getLastModifiedAt())
                .isWriter(isWriter)
                .build();
    }

}
