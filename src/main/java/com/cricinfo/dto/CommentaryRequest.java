package com.cricinfo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CommentaryRequest(
        @NotNull Long matchId,
        Integer overNumber,
        Integer ballNumber,
        @NotBlank String text,
        Integer runsOnBall,
        boolean wicket
) {
}
