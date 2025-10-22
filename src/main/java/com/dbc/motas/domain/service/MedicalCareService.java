package com.dbc.motas.domain.service;

import com.dbc.motas.domain.dto.common.PageResponseDTO;
import com.dbc.motas.domain.dto.medical_care.CreateMedicalCareDTO;
import com.dbc.motas.domain.dto.medical_care.MedicalCareDTO;
import com.dbc.motas.domain.dto.medical_care.UpdateMedicalCareDTO;
import com.dbc.motas.domain.repository.MedicalCareRepository;
import org.springframework.stereotype.Service;

@Service
public class MedicalCareService {
    private final MedicalCareRepository medicalCareRepository;

    public MedicalCareService(MedicalCareRepository medicalCareRepository) {
        this.medicalCareRepository = medicalCareRepository;
    }

    public PageResponseDTO<MedicalCareDTO> getAll() {
        return this.medicalCareRepository.getAll(0, 10);
    }

    public MedicalCareDTO getById(Integer id) {
        return this.medicalCareRepository.getById(id);
    }

    public MedicalCareDTO create(CreateMedicalCareDTO createMedicalCareDTO) {
        return this.medicalCareRepository.create(createMedicalCareDTO);
    }

    public MedicalCareDTO update(Integer id, UpdateMedicalCareDTO updateMedicalCareDTO) {
        return this.medicalCareRepository.update(id, updateMedicalCareDTO);
    }

    public void delete(Integer id) {
        this.medicalCareRepository.delete(id);
    }
}
