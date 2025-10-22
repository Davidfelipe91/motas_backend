package com.dbc.motas.persistence.crud;

import com.dbc.motas.persistence.entity.MedicalCareEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.ListPagingAndSortingRepository;

public interface CrudMedicalCare extends ListPagingAndSortingRepository<MedicalCareEntity, Integer>, CrudRepository<MedicalCareEntity, Integer> {
}
