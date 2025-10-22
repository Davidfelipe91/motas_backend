package com.dbc.motas.domain.repository;

import com.dbc.motas.domain.dto.common.PageResponseDTO;
import com.dbc.motas.domain.dto.pet.CreatePetDTO;
import com.dbc.motas.domain.dto.pet.PetDTO;
import com.dbc.motas.domain.dto.pet.UpdatePetDTO;

public interface PetRepository {
    PageResponseDTO<PetDTO> getAll(int page, int elements);

    PetDTO getById(Integer id);

    PetDTO create(CreatePetDTO createPetDTO);

    PetDTO update(Integer id, UpdatePetDTO updatePetDTO);

    void delete(Integer id);
}
