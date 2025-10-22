package com.dbc.motas.unit;

import com.dbc.motas.domain.dto.common.PageResponseDTO;
import com.dbc.motas.domain.dto.medical_record.CreateMedicalRecordDTO;
import com.dbc.motas.domain.dto.medical_record.MedicalRecordDTO;
import com.dbc.motas.domain.dto.medical_record.UpdateMedicalRecordDTO;
import com.dbc.motas.domain.dto.pet.PetDTO;
import com.dbc.motas.domain.enums.Specie;
import com.dbc.motas.domain.repository.MedicalRecordRepository;
import com.dbc.motas.domain.service.MedicalRecordService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class MedicalRecordUnitTest {
    private MedicalRecordRepository medicalRecordRepository;
    private MedicalRecordService medicalRecordService;

    @BeforeEach
    void setUp() {
        medicalRecordRepository = Mockito.mock(MedicalRecordRepository.class);
        medicalRecordService = new MedicalRecordService(medicalRecordRepository);
    }

    @Test
    void testGetAll() {
        PetDTO pet1 = new PetDTO(1, "Luna", 3, Specie.CANINE, "Labrador");
        PetDTO pet2 = new PetDTO(2, "Max", 5, Specie.FELINE, "Persa");

        MedicalRecordDTO record1 = new MedicalRecordDTO(1, "Sin antecedentes", pet1);
        MedicalRecordDTO record2 = new MedicalRecordDTO(2, "Alergia a la penicilina", pet2);

        PageResponseDTO<MedicalRecordDTO> mockPage = new PageResponseDTO<>(
                List.of(record1, record2),
                0,
                10,
                2,
                1,
                true
        );

        when(medicalRecordRepository.getAll(0, 10)).thenReturn(mockPage);
        PageResponseDTO<MedicalRecordDTO> result = medicalRecordService.getAll();

        assertNotNull(result);
        assertEquals(2, result.content().size());
        assertEquals("Luna", result.content().get(0).pet().name());
        assertTrue(result.last());
        assertEquals(1, result.totalPages());
        verify(medicalRecordRepository, times(1)).getAll(0, 10);
    }

    @Test
    void testGetById() {
        PetDTO petDTO = new PetDTO(1, "Luna", 3, Specie.CANINE, "Labrador");
        MedicalRecordDTO recordDTO = new MedicalRecordDTO(1, "Sin antecedentes", petDTO);

        when(medicalRecordRepository.getById(1)).thenReturn(recordDTO);

        MedicalRecordDTO result = medicalRecordService.getById(1);

        assertNotNull(result);
        assertEquals("Sin antecedentes", result.pathologicalHistory());
        assertEquals("Luna", result.pet().name());
        verify(medicalRecordRepository, times(1)).getById(1);
    }

    @Test
    void testCreate() {
        CreateMedicalRecordDTO createDTO = new CreateMedicalRecordDTO("Historial nuevo", 1);

        PetDTO petDTO = new PetDTO(1, "Rocky", 2, Specie.CANINE, "Beagle");

        MedicalRecordDTO savedDTO = new MedicalRecordDTO(10, "Historial nuevo", petDTO);

        when(medicalRecordRepository.create(createDTO)).thenReturn(savedDTO);

        MedicalRecordDTO result = medicalRecordService.create(createDTO);

        assertNotNull(result);
        assertEquals(10, result.id());
        assertEquals("Historial nuevo", result.pathologicalHistory());
        assertEquals("Rocky", result.pet().name());
        verify(medicalRecordRepository, times(1)).create(createDTO);
    }

    @Test
    void testUpdate() {
        UpdateMedicalRecordDTO updateDTO = new UpdateMedicalRecordDTO("Historial actualizado", 2);

        PetDTO updatedPetDTO = new PetDTO(2, "Max", 4, Specie.FELINE, "Siamés");

        MedicalRecordDTO updatedDTO = new MedicalRecordDTO(5, "Historial actualizado", updatedPetDTO);

        when(medicalRecordRepository.update(5, updateDTO)).thenReturn(updatedDTO);

        MedicalRecordDTO result = medicalRecordService.update(5, updateDTO);

        assertNotNull(result);
        assertEquals("Historial actualizado", result.pathologicalHistory());
        assertEquals("Max", result.pet().name());
        verify(medicalRecordRepository, times(1)).update(5, updateDTO);
    }

    @Test
    void testDelete() {
        doNothing().when(medicalRecordRepository).delete(3);

        medicalRecordService.delete(3);

        verify(medicalRecordRepository, times(1)).delete(3);
    }


}
