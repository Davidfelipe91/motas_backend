package com.dbc.motas.domain.dto.medical_care;

import com.dbc.motas.domain.dto.medical_record.MedicalRecordDTO;
import com.dbc.motas.domain.dto.pet.PetDTO;
import com.dbc.motas.domain.dto.veterinarian.VeterinarianDTO;

import java.time.LocalDateTime;

public record CreateMedicalCareDTO(
        LocalDateTime date,
        String diagnosis,
        String treatment,
        String notes,
        Integer veterinarianId,
        Integer petId,
        Integer medicalRecordId
) {
}

