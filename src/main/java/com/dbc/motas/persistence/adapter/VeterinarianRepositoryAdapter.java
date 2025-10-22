package com.dbc.motas.persistence.adapter;

import com.dbc.motas.domain.dto.common.PageResponseDTO;

import com.dbc.motas.domain.dto.veterinarian.CreateVeterinarianDTO;
import com.dbc.motas.domain.dto.veterinarian.UpdateVeterinarianDTO;
import com.dbc.motas.domain.dto.veterinarian.VeterinarianDTO;
import com.dbc.motas.domain.repository.VeterinarianRepository;
import com.dbc.motas.persistence.crud.CrudVeterinarian;
import com.dbc.motas.persistence.entity.VeterinarianEntity;
import com.dbc.motas.persistence.mapper.PageMapper;
import com.dbc.motas.persistence.mapper.VeterinarianMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@Repository
public class VeterinarianRepositoryAdapter implements VeterinarianRepository {
    private final CrudVeterinarian crudVeterinarianEntity;
    private final VeterinarianMapper veterinarianMapper;
    private final PageMapper pageMapper;

    public VeterinarianRepositoryAdapter(CrudVeterinarian crudVeterinarianEntity, VeterinarianMapper veterinarianMapper, PageMapper pageMapper) {
        this.crudVeterinarianEntity = crudVeterinarianEntity;
        this.veterinarianMapper = veterinarianMapper;
        this.pageMapper = pageMapper;
    }

    @Override
    public PageResponseDTO<VeterinarianDTO> getAll(int page, int elements) {
        Pageable pageable = PageRequest.of(page, elements);
        Page<VeterinarianEntity> veterinarianPage = this.crudVeterinarianEntity.findAll(pageable);

        Page<VeterinarianDTO> veterinarianDtoPage = veterinarianPage.map(veterinarianMapper::toDto);
        return pageMapper.toDto(veterinarianDtoPage);
    }

    @Override
    public VeterinarianDTO getById(Integer id) {
        VeterinarianEntity veterinarianEntity = this.crudVeterinarianEntity.findById(id).orElse(null);
        return this.veterinarianMapper.toDto(veterinarianEntity);
    }

    @Override
    public VeterinarianDTO create(CreateVeterinarianDTO createVeterinarianDTO) {
        VeterinarianEntity veterinarianEntity = this.veterinarianMapper.toEntity(createVeterinarianDTO);
        return this.veterinarianMapper.toDto(this.crudVeterinarianEntity.save(veterinarianEntity));
    }

    @Override
    public VeterinarianDTO update(Integer id, UpdateVeterinarianDTO updateVeterinarianDTO) {
        VeterinarianEntity veterinarianEntity = this.crudVeterinarianEntity.findById(id).orElse(null);
        if (veterinarianEntity == null) return null;

        this.veterinarianMapper.updateEntityFromDto(updateVeterinarianDTO, veterinarianEntity);
        return this.veterinarianMapper.toDto(this.crudVeterinarianEntity.save(veterinarianEntity));
    }

    @Override
    public void delete(Integer id) {
        this.crudVeterinarianEntity.deleteById(id);
    }
}
