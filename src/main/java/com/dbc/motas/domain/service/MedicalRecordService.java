package com.dbc.motas.domain.service;

import com.dbc.motas.domain.dto.common.PageResponseDTO;
import com.dbc.motas.domain.dto.medical_record.CreateMedicalRecordDTO;
import com.dbc.motas.domain.dto.medical_record.MedicalRecordDTO;
import com.dbc.motas.domain.dto.medical_record.UpdateMedicalRecordDTO;
import com.dbc.motas.domain.repository.MedicalRecordRepository;
import org.springframework.stereotype.Service;

@Service
public class MedicalRecordService {
    private final MedicalRecordRepository medicalRecordRepository;

    public MedicalRecordService(MedicalRecordRepository medicalRecordRepository) {
        this.medicalRecordRepository = medicalRecordRepository;
    }

    public PageResponseDTO<MedicalRecordDTO> getAll() {
        return this.medicalRecordRepository.getAll(0, 10);
    }

    public MedicalRecordDTO getById(Integer id) {
        return this.medicalRecordRepository.getById(id);
    }

    public MedicalRecordDTO create(CreateMedicalRecordDTO createMedicalRecordDTO) {
        return this.medicalRecordRepository.create(createMedicalRecordDTO);
    }

    public MedicalRecordDTO update(Integer id, UpdateMedicalRecordDTO updateMedicalRecordDTO) {
        return this.medicalRecordRepository.update(id, updateMedicalRecordDTO);
    }

    public void delete(Integer id) {
        this.medicalRecordRepository.delete(id);
    }

}
