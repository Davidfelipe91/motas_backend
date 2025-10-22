package com.dbc.motas.domain.service;

import com.dbc.motas.domain.dto.common.PageResponseDTO;

import com.dbc.motas.domain.dto.veterinarian.CreateVeterinarianDTO;
import com.dbc.motas.domain.dto.veterinarian.UpdateVeterinarianDTO;
import com.dbc.motas.domain.dto.veterinarian.VeterinarianDTO;
import com.dbc.motas.domain.repository.VeterinarianRepository;
import org.springframework.stereotype.Service;

@Service
public class VeterinarianService {
    private final VeterinarianRepository veterinarianRepository;

    public VeterinarianService(VeterinarianRepository veterinarianRepository) {
        this.veterinarianRepository = veterinarianRepository;
    }

    public PageResponseDTO<VeterinarianDTO> getAll() {
        return this.veterinarianRepository.getAll(0, 10);
    }

    public VeterinarianDTO getById(Integer id) {
        return this.veterinarianRepository.getById(id);
    }

    public VeterinarianDTO create(CreateVeterinarianDTO createVeterinarianDTO) {
        return this.veterinarianRepository.create(createVeterinarianDTO);
    }

    public VeterinarianDTO update(Integer id, UpdateVeterinarianDTO updateVeterinarianDTO) {
        return this.veterinarianRepository.update(id, updateVeterinarianDTO);
    }

    public void delete(Integer id) {
        this.veterinarianRepository.delete(id);
    }
}
