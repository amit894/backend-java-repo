package com.cricinfo.dto;

import com.cricinfo.domain.enums.MatchFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record SeriesRequest(
        @NotBlank String name,
        @NotNull MatchFormat format,
        LocalDate startDate,
        LocalDate endDate
) {
}
