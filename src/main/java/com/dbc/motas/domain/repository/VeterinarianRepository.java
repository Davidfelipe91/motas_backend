package com.dbc.motas.domain.repository;

import com.dbc.motas.domain.dto.common.PageResponseDTO;
import com.dbc.motas.domain.dto.veterinarian.CreateVeterinarianDTO;
import com.dbc.motas.domain.dto.veterinarian.UpdateVeterinarianDTO;
import com.dbc.motas.domain.dto.veterinarian.VeterinarianDTO;

public interface VeterinarianRepository {
    PageResponseDTO<VeterinarianDTO> getAll(int page, int elements);

    VeterinarianDTO getById(Integer id);

    VeterinarianDTO create(CreateVeterinarianDTO createVeterinarianDTO);

    VeterinarianDTO update(Integer id, UpdateVeterinarianDTO updateVeterinarianDTO);

    void delete(Integer id);
}
