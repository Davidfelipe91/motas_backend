package com.dbc.motas.persistence.adapter;

import com.dbc.motas.domain.dto.common.PageResponseDTO;
import com.dbc.motas.domain.dto.pet.CreatePetDTO;
import com.dbc.motas.domain.dto.pet.PetDTO;
import com.dbc.motas.domain.dto.pet.UpdatePetDTO;
import com.dbc.motas.domain.repository.PetRepository;
import com.dbc.motas.persistence.crud.CrudPetEntity;
import com.dbc.motas.persistence.entity.PetEntity;
import com.dbc.motas.persistence.mapper.PageMapper;
import com.dbc.motas.persistence.mapper.PetMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@Repository
public class PetRepositoryAdapter implements PetRepository {
    private final CrudPetEntity crudPetEntity;
    private final PetMapper petMapper;
    private final PageMapper pageMapper;

    public PetRepositoryAdapter(CrudPetEntity crudPetEntity, PetMapper petMapper, PageMapper pageMapper) {
        this.crudPetEntity = crudPetEntity;
        this.petMapper = petMapper;
        this.pageMapper = pageMapper;
    }

    @Override
    public PageResponseDTO<PetDTO> getAll(int page, int elements) {
        Pageable pageable = PageRequest.of(page, elements);
        Page<PetEntity> petPage = this.crudPetEntity.findAll(pageable);

        Page<PetDTO> petDtoPage = petPage.map(petMapper::toDto);
        return pageMapper.toDto(petDtoPage);
    }

    @Override
    public PetDTO getById(Integer id) {
        PetEntity petEntity = this.crudPetEntity.findById(id).orElse(null);
        return this.petMapper.toDto(petEntity);
    }

    @Override
    public PetDTO create(CreatePetDTO createPetDTO) {
        PetEntity petEntity = this.petMapper.toEntity(createPetDTO);
        return this.petMapper.toDto(this.crudPetEntity.save(petEntity));
    }

    @Override
    public PetDTO update(Integer id, UpdatePetDTO updatePetDTO) {
        PetEntity petEntity = this.crudPetEntity.findById(id).orElse(null);
        if (petEntity == null) return null;

//        if (petEntity.getSpecies().equals("FELINEx")) {
//            throw new SpeciesValueUnacceptedException(petEntity.getSpecies());
//        }

        this.petMapper.updateEntityFromDto(updatePetDTO, petEntity);
        return this.petMapper.toDto(this.crudPetEntity.save(petEntity));
    }

    @Override
    public void delete(Integer id) {
        this.crudPetEntity.deleteById(id);
    }
}
