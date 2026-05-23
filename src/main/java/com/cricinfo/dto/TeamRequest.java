package com.cricinfo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TeamRequest(
        @NotBlank String name,
        @NotBlank @Size(min = 2, max = 3) String shortName,
        String country
) {
}
