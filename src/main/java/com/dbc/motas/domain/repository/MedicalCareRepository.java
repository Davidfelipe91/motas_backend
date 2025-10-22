package com.dbc.motas.domain.repository;


import com.dbc.motas.domain.dto.common.PageResponseDTO;
import com.dbc.motas.domain.dto.medical_care.CreateMedicalCareDTO;
import com.dbc.motas.domain.dto.medical_care.MedicalCareDTO;
import com.dbc.motas.domain.dto.medical_care.UpdateMedicalCareDTO;

public interface MedicalCareRepository {
    PageResponseDTO<MedicalCareDTO> getAll(int page, int elements);

    MedicalCareDTO getById(Integer id);

    MedicalCareDTO create(CreateMedicalCareDTO createMedicalCareDTO);

    MedicalCareDTO update(Integer id, UpdateMedicalCareDTO updateMedicalCareDTO);

    void delete(Integer id);
}
