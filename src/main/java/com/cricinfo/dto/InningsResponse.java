package com.cricinfo.dto;

import java.util.List;

public record InningsResponse(
        Long id,
        Integer inningsNumber,
        String battingTeam,
        Integer totalRuns,
        Integer totalWickets,
        Double oversBowled,
        String extras,
        List<BattingLineResponse> batting,
        List<BowlingLineResponse> bowling
) {
}
