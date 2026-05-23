package com.cricinfo.dto;

import com.cricinfo.domain.enums.WicketType;

public record BattingLineResponse(
        String player,
        Integer runs,
        Integer ballsFaced,
        Integer fours,
        Integer sixes,
        WicketType dismissal,
        String dismissedBy,
        boolean notOut
) {
}
