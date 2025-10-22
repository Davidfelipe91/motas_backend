package com.dbc.motas.domain.dto.medical_care;

import com.dbc.motas.domain.dto.medical_record.MedicalRecordDTO;
import com.dbc.motas.domain.dto.pet.PetDTO;
import com.dbc.motas.domain.dto.veterinarian.VeterinarianDTO;
import com.dbc.motas.persistence.entity.MedicalRecordEntity;
import com.dbc.motas.persistence.entity.PetEntity;
import com.dbc.motas.persistence.entity.VeterinarianEntity;

import java.time.LocalDateTime;

public record MedicalCareDTO(
        Integer id,
        LocalDateTime date,
        String diagnosis,
        String treatment,
        String notes,
        VeterinarianDTO veterinarian,
        PetDTO pet,
        MedicalRecordDTO medicalRecord
) {
}








