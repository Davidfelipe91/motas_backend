package com.dbc.motas.domain.dto.veterinarian;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateVeterinarianDTO(
        @NotNull(message = "TP is obligatory")
        @Positive(message = "TP must be a positive number")
        Integer tp,

        @NotBlank(message = "DocumentId is obligatory")
        String documentId,

        @NotBlank(message = "First name is obligatory")
        String firstName,

        @NotBlank(message = "Last name is obligatory")
        String lastName,

        String email,

        String phoneNumber,

        String address
) {
}
