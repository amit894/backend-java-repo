package com.cricinfo.dto;

import com.cricinfo.domain.enums.MatchFormat;
import java.time.LocalDate;

public record SeriesResponse(Long id, String name, MatchFormat format, LocalDate startDate, LocalDate endDate) {
}
