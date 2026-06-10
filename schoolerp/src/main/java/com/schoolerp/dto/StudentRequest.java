package com.schoolerp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record StudentRequest(
        @NotBlank String firstName,
        @NotBlank String lastName,
        @NotBlank String grade,
        @NotBlank String admissionNumber,
        @NotBlank
        @Pattern(regexp = "^[0-9+\\-() ]{7,20}$", message = "guardianPhone must be a valid phone number")
        String guardianPhone
) {
}
