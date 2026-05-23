package com.cricinfo.dto;

import com.cricinfo.domain.enums.BattingStyle;
import com.cricinfo.domain.enums.BowlingStyle;
import com.cricinfo.domain.enums.PlayerRole;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record PlayerRequest(
        @NotBlank String fullName,
        String displayName,
        @NotNull PlayerRole role,
        BattingStyle battingStyle,
        BowlingStyle bowlingStyle,
        @NotNull Long teamId
) {
}
