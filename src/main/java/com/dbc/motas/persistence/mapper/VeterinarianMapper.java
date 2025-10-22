package com.dbc.motas.persistence.mapper;

import com.dbc.motas.domain.dto.veterinarian.CreateVeterinarianDTO;
import com.dbc.motas.domain.dto.veterinarian.UpdateVeterinarianDTO;
import com.dbc.motas.domain.dto.veterinarian.VeterinarianDTO;
import com.dbc.motas.persistence.entity.VeterinarianEntity;
import org.mapstruct.InheritConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface VeterinarianMapper {
    VeterinarianDTO toDto(VeterinarianEntity entity);

    List<VeterinarianDTO> toDto(Iterable<VeterinarianEntity> entity);

    @InheritConfiguration
    VeterinarianEntity toEntity(CreateVeterinarianDTO createVeterinarianDTO);

    void updateEntityFromDto(UpdateVeterinarianDTO updateVeterinarianDTO, @MappingTarget VeterinarianEntity veterinarianEntity);
}
