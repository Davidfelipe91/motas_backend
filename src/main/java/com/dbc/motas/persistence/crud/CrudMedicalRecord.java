package com.dbc.motas.persistence.crud;

import com.dbc.motas.persistence.entity.MedicalRecordEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.ListPagingAndSortingRepository;

public interface CrudMedicalRecord extends ListPagingAndSortingRepository<MedicalRecordEntity, Integer>, CrudRepository<MedicalRecordEntity, Integer> {
}
