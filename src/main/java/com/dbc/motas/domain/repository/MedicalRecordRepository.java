package com.dbc.motas.domain.repository;

import com.dbc.motas.domain.dto.common.PageResponseDTO;
import com.dbc.motas.domain.dto.medical_record.CreateMedicalRecordDTO;
import com.dbc.motas.domain.dto.medical_record.MedicalRecordDTO;
import com.dbc.motas.domain.dto.medical_record.UpdateMedicalRecordDTO;


public interface MedicalRecordRepository {
    PageResponseDTO<MedicalRecordDTO> getAll(int page, int elements);

    MedicalRecordDTO getById(Integer id);

    MedicalRecordDTO create(CreateMedicalRecordDTO createMedicalRecordDTO);

    MedicalRecordDTO update(Integer id, UpdateMedicalRecordDTO updateMedicalRecordDTO);

    void delete(Integer id);
}
