package com.dbc.motas.persistence.mapper;

import com.dbc.motas.domain.dto.medical_record.CreateMedicalRecordDTO;
import com.dbc.motas.domain.dto.medical_record.MedicalRecordDTO;
import com.dbc.motas.domain.dto.medical_record.UpdateMedicalRecordDTO;
import com.dbc.motas.persistence.entity.MedicalRecordEntity;
import org.mapstruct.InheritConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring", uses = {PetMapper.class})
public interface MedicalRecordMapper {
    MedicalRecordDTO toDto(MedicalRecordEntity medicalRecordEntity);

    List<MedicalRecordDTO> toDto(Iterable<MedicalRecordEntity> medicalRecordEntities);

    @InheritConfiguration
    @Mapping(source = "petId", target = "pet.id")
    MedicalRecordEntity toEntity(CreateMedicalRecordDTO createMedicalRecordDTO);

    @Mapping(target = "pet", ignore = true)
    void updateEntityFromDto(UpdateMedicalRecordDTO updateMedicalRecordDTO, @MappingTarget MedicalRecordEntity medicalRecordEntity);
}
