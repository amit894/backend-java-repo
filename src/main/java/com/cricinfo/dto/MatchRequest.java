package com.cricinfo.dto;

import com.cricinfo.domain.enums.MatchFormat;
import com.cricinfo.domain.enums.MatchStatus;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public record MatchRequest(
        Long seriesId,
        @NotNull Long teamAId,
        @NotNull Long teamBId,
        Long venueId,
        @NotNull MatchFormat format,
        MatchStatus status,
        LocalDateTime scheduledAt,
        String tossWinner,
        String tossDecision
) {
}
