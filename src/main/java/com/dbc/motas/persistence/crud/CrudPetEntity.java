package com.dbc.motas.persistence.crud;

import com.dbc.motas.persistence.entity.PetEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.ListPagingAndSortingRepository;

public interface CrudPetEntity extends ListPagingAndSortingRepository<PetEntity,Integer>, CrudRepository<PetEntity, Integer> {
}
