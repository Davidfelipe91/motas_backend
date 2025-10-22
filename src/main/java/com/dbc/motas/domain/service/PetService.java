package com.dbc.motas.domain.service;

import com.dbc.motas.domain.dto.common.PageResponseDTO;
import com.dbc.motas.domain.dto.pet.CreatePetDTO;
import com.dbc.motas.domain.dto.pet.PetDTO;
import com.dbc.motas.domain.dto.pet.UpdatePetDTO;
import com.dbc.motas.domain.repository.PetRepository;
import org.springframework.stereotype.Service;

@Service
public class PetService {
    private final PetRepository petRepository;

    public PetService(PetRepository petRepository) {
        this.petRepository = petRepository;
    }

    public PageResponseDTO<PetDTO> getAll() {
        return this.petRepository.getAll(0, 10);
    }

    public PetDTO getById(Integer id) {
        return this.petRepository.getById(id);
    }

    public PetDTO create(CreatePetDTO createPetDTO) {
        return this.petRepository.create(createPetDTO);
    }

    public PetDTO update(Integer id, UpdatePetDTO updatePetDTO) {
        return this.petRepository.update(id, updatePetDTO);
    }

    public void delete(Integer id) {
        this.petRepository.delete(id);
    }

}
