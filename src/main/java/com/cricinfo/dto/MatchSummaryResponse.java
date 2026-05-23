package com.cricinfo.dto;

import com.cricinfo.domain.enums.MatchFormat;
import com.cricinfo.domain.enums.MatchStatus;
import java.time.LocalDateTime;

public record MatchSummaryResponse(
        Long id,
        String seriesName,
        String teamA,
        String teamB,
        String venue,
        MatchFormat format,
        MatchStatus status,
        LocalDateTime scheduledAt,
        String resultSummary,
        String tossWinner,
        String tossDecision
) {
}
