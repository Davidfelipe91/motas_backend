package com.dbc.motas.persistence.mapper;

import com.dbc.motas.domain.dto.pet.CreatePetDTO;
import com.dbc.motas.domain.dto.pet.PetDTO;
import com.dbc.motas.domain.dto.pet.UpdatePetDTO;
import com.dbc.motas.persistence.entity.PetEntity;
import org.mapstruct.InheritConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PetMapper {
    @Mapping(source = "id", target = "id")
    @Mapping(source = "name", target = "name")
    @Mapping(source = "age", target = "age")
    @Mapping(source = "species", target = "species")
    @Mapping(source = "breed", target = "breed")
    PetDTO toDto(PetEntity petEntity);

    List<PetDTO> toDto(Iterable<PetEntity> petEntity);

    @InheritConfiguration
    PetEntity toEntity(CreatePetDTO createPetDTO);

    @Mapping(source = "name", target = "name")
    @Mapping(source = "age", target = "age")
    @Mapping(source = "species", target = "species")
    @Mapping(source = "breed", target = "breed")
    void updateEntityFromDto(UpdatePetDTO updatePetDTO, @MappingTarget PetEntity petEntity);
}




