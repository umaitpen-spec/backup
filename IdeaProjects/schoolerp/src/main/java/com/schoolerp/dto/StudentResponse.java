package com.schoolerp.dto;

public record StudentResponse(
        Long id,
        String firstName,
        String lastName,
        String grade,
        String admissionNumber,
        String guardianPhone
) {
}
