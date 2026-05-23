package com.cricinfo.dto;

import com.cricinfo.domain.enums.BattingStyle;
import com.cricinfo.domain.enums.BowlingStyle;
import com.cricinfo.domain.enums.PlayerRole;

public record PlayerResponse(
        Long id,
        String fullName,
        String displayName,
        PlayerRole role,
        BattingStyle battingStyle,
        BowlingStyle bowlingStyle,
        Long teamId,
        String teamName
) {
}
