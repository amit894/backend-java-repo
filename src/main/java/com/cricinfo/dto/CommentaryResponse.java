package com.cricinfo.dto;

import java.time.LocalDateTime;

public record CommentaryResponse(
        Long id,
        Integer overNumber,
        Integer ballNumber,
        String text,
        Integer runsOnBall,
        boolean wicket,
        LocalDateTime timestamp
) {
}
