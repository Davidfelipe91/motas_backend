package com.dbc.motas.persistence.crud;

import com.dbc.motas.persistence.entity.VeterinarianEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.ListPagingAndSortingRepository;

public interface CrudVeterinarian extends ListPagingAndSortingRepository<VeterinarianEntity, Integer>, CrudRepository<VeterinarianEntity, Integer> {
}
