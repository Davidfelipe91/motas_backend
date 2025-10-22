package com.dbc.motas.persistence.mapper;


import com.dbc.motas.domain.dto.medical_care.CreateMedicalCareDTO;
import com.dbc.motas.domain.dto.medical_care.MedicalCareDTO;
import com.dbc.motas.domain.dto.medical_care.UpdateMedicalCareDTO;
import com.dbc.motas.persistence.entity.MedicalCareEntity;
import org.mapstruct.InheritConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring", uses = {
        PetMapper.class,
        MedicalRecordMapper.class,
        VeterinarianMapper.class
})
public interface MedicalCareMapper {
    MedicalCareDTO toDto(MedicalCareEntity medicalCare);

    List<MedicalCareDTO> toDto(Iterable<MedicalCareEntity> medicalCare);

    @InheritConfiguration
    @Mapping(source = "veterinarianId", target = "veterinarian.id")
    @Mapping(source = "petId", target = "pet.id")
    @Mapping(source = "medicalRecordId", target = "medicalRecord.id")
    MedicalCareEntity toEntity(CreateMedicalCareDTO createMedicalCareDTO);

    @Mapping(target = "veterinarian", ignore = true)
    @Mapping(target = "pet", ignore = true)
    @Mapping(target = "medicalRecord", ignore = true)
    void updateEntityFromDto(UpdateMedicalCareDTO updateMedicalCareDTO, @MappingTarget MedicalCareEntity medicalCare);
}
