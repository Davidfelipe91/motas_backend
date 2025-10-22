package com.dbc.motas.domain.dto.medical_record;

import jakarta.validation.constraints.NotNull;

public record CreateMedicalRecordDTO(
        String pathologicalHistory,

        @NotNull(message = "Pet id is obligatory")
        Integer petId
) {
}
