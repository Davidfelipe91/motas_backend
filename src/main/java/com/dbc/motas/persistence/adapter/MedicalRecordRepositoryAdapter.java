package com.dbc.motas.persistence.adapter;

import com.dbc.motas.domain.dto.common.PageResponseDTO;
import com.dbc.motas.domain.dto.medical_record.CreateMedicalRecordDTO;
import com.dbc.motas.domain.dto.medical_record.MedicalRecordDTO;
import com.dbc.motas.domain.dto.medical_record.UpdateMedicalRecordDTO;
import com.dbc.motas.domain.repository.MedicalRecordRepository;

import com.dbc.motas.persistence.crud.CrudMedicalRecord;
import com.dbc.motas.persistence.entity.MedicalRecordEntity;
import com.dbc.motas.persistence.entity.PetEntity;
import com.dbc.motas.persistence.mapper.MedicalRecordMapper;
import com.dbc.motas.persistence.mapper.PageMapper;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@Repository
public class MedicalRecordRepositoryAdapter implements MedicalRecordRepository {
    private final CrudMedicalRecord crudMedicalRecord;
    private final MedicalRecordMapper medicalRecordMapper;
    private final PageMapper pageMapper;
    private final EntityManager entityManager;

    public MedicalRecordRepositoryAdapter(CrudMedicalRecord crudMedicalRecord, MedicalRecordMapper medicalRecordMapper, PageMapper pageMapper, EntityManager entityManager) {
        this.crudMedicalRecord = crudMedicalRecord;
        this.medicalRecordMapper = medicalRecordMapper;
        this.pageMapper = pageMapper;

        this.entityManager = entityManager;
    }

    @Override
    public PageResponseDTO<MedicalRecordDTO> getAll(int page, int elements) {
        Pageable pageable = PageRequest.of(page, elements);
        Page<MedicalRecordEntity> medicalRecordPage = this.crudMedicalRecord.findAll(pageable);

        Page<MedicalRecordDTO> medicalRecord = medicalRecordPage.map(medicalRecordMapper::toDto);
        return pageMapper.toDto(medicalRecord);
    }

    @Override
    public MedicalRecordDTO getById(Integer id) {
        MedicalRecordEntity medicalRecordEntity = this.crudMedicalRecord.findById(id).orElse(null);
        return this.medicalRecordMapper.toDto(medicalRecordEntity);
    }

    @Override
    @Transactional
    public MedicalRecordDTO create(CreateMedicalRecordDTO createMedicalRecordDTO) {
        MedicalRecordEntity medicalRecordEntity = this.medicalRecordMapper.toEntity(createMedicalRecordDTO);
        medicalRecordEntity = this.crudMedicalRecord.save(medicalRecordEntity);

        entityManager.refresh(medicalRecordEntity);

        return this.medicalRecordMapper.toDto(medicalRecordEntity);

    }

    @Override
    @Transactional
    public MedicalRecordDTO update(Integer id, UpdateMedicalRecordDTO updateMedicalRecordDTO) {
        MedicalRecordEntity medicalRecordEntity = this.crudMedicalRecord.findById(id).orElse(null);
        if (medicalRecordEntity == null) return null;

        if (updateMedicalRecordDTO.petId() != null) {
            PetEntity pet = entityManager.getReference(PetEntity.class, updateMedicalRecordDTO.petId());
            medicalRecordEntity.setPet(pet);
        }

        this.medicalRecordMapper.updateEntityFromDto(updateMedicalRecordDTO, medicalRecordEntity);
        return this.medicalRecordMapper.toDto(this.crudMedicalRecord.save(medicalRecordEntity));
    }

    @Override
    @Transactional
    public void delete(Integer id) {
//        MedicalRecordDTO medicalRecordDTO = this.getById(id);
//
//        this.crudMedicalRecord.deleteById(id);

        MedicalRecordEntity medicalRecordEntity = crudMedicalRecord.findById(id).orElse(null);
        if (medicalRecordEntity == null) return;

        PetEntity petEntity = medicalRecordEntity.getPet();

        if (petEntity != null) {
            petEntity.setMedicalRecord(null);
            medicalRecordEntity.setPet(null);
        }

        crudMedicalRecord.deleteById(id);
    }
}
