package com.dbc.motas.persistence.adapter;

import com.dbc.motas.domain.dto.common.PageResponseDTO;

import com.dbc.motas.domain.dto.medical_care.CreateMedicalCareDTO;
import com.dbc.motas.domain.dto.medical_care.MedicalCareDTO;
import com.dbc.motas.domain.dto.medical_care.UpdateMedicalCareDTO;
import com.dbc.motas.domain.repository.MedicalCareRepository;
import com.dbc.motas.persistence.crud.CrudMedicalCare;
import com.dbc.motas.persistence.entity.MedicalCareEntity;
import com.dbc.motas.persistence.entity.MedicalRecordEntity;
import com.dbc.motas.persistence.entity.PetEntity;
import com.dbc.motas.persistence.entity.VeterinarianEntity;
import com.dbc.motas.persistence.mapper.MedicalCareMapper;
import com.dbc.motas.persistence.mapper.PageMapper;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@Repository
public class MedicalCareAdapter implements MedicalCareRepository {

    private final CrudMedicalCare crudMedicalCare;
    private final MedicalCareMapper medicalCareMapper;
    private final PageMapper pageMapper;
    private final EntityManager entityManager;

    public MedicalCareAdapter(CrudMedicalCare crudMedicalCare, MedicalCareMapper medicalCareMapper, PageMapper pageMapper, EntityManager entityManager) {
        this.crudMedicalCare = crudMedicalCare;
        this.medicalCareMapper = medicalCareMapper;
        this.pageMapper = pageMapper;

        this.entityManager = entityManager;
    }

    @Override
    public PageResponseDTO<MedicalCareDTO> getAll(int page, int elements) {
        Pageable pageable = PageRequest.of(page, elements);
        Page<MedicalCareEntity> medicalCarePage = this.crudMedicalCare.findAll(pageable);

        Page<MedicalCareDTO> medicalCareDtoPage = medicalCarePage.map(medicalCareMapper::toDto);
        return pageMapper.toDto(medicalCareDtoPage);
    }

    @Override
    public MedicalCareDTO getById(Integer id) {
        MedicalCareEntity medicalCareEntity = this.crudMedicalCare.findById(id).orElse(null);
        return this.medicalCareMapper.toDto(medicalCareEntity);
    }

    @Override
    @Transactional
    public MedicalCareDTO create(CreateMedicalCareDTO createMedicalCareDTO) {
        MedicalCareEntity medicalCareEntity = this.medicalCareMapper.toEntity(createMedicalCareDTO);
        medicalCareEntity = this.crudMedicalCare.save(medicalCareEntity);

        entityManager.refresh(medicalCareEntity);

        return this.medicalCareMapper.toDto(medicalCareEntity);
    }

    @Override
    @Transactional
    public MedicalCareDTO update(Integer id, UpdateMedicalCareDTO updateMedicalCareDTO) {
        MedicalCareEntity medicalCareEntity = this.crudMedicalCare.findById(id).orElse(null);
        if (medicalCareEntity == null) return null;

        if(updateMedicalCareDTO.veterinarianId() != null){
            VeterinarianEntity veterinarianEntity = entityManager.getReference(VeterinarianEntity.class, updateMedicalCareDTO.veterinarianId());
            medicalCareEntity.setVeterinarian(veterinarianEntity);
        }

        if(updateMedicalCareDTO.petId() != null){
            PetEntity petEntity = entityManager.getReference(PetEntity.class, updateMedicalCareDTO.petId());
            medicalCareEntity.setPet(petEntity);
        }

        if(updateMedicalCareDTO.medicalRecordId() != null){
            MedicalRecordEntity medicalRecordEntity = entityManager.getReference(MedicalRecordEntity.class, updateMedicalCareDTO.medicalRecordId());
            medicalCareEntity.setMedicalRecord(medicalRecordEntity);
        }

        this.medicalCareMapper.updateEntityFromDto(updateMedicalCareDTO, medicalCareEntity);
        return this.medicalCareMapper.toDto(this.crudMedicalCare.save(medicalCareEntity));
    }

    @Override
    public void delete(Integer id) {
        this.crudMedicalCare.deleteById(id);
    }
}
