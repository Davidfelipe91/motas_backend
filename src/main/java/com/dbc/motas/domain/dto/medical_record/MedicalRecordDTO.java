package com.dbc.motas.domain.dto.medical_record;

import com.dbc.motas.domain.dto.pet.PetDTO;
import com.dbc.motas.persistence.entity.PetEntity;

public record MedicalRecordDTO(
        Integer id,
        String pathologicalHistory,
        PetDTO pet
) {
}
