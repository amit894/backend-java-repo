package com.cricinfo.dto;

import jakarta.validation.constraints.NotBlank;

public record VenueRequest(
        @NotBlank String name,
        String city,
        String country,
        Integer capacity
) {
}
