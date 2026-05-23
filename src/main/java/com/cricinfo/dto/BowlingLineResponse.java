package com.cricinfo.dto;

public record BowlingLineResponse(
        String player,
        Double overs,
        Integer maidens,
        Integer runsConceded,
        Integer wickets
) {
}
