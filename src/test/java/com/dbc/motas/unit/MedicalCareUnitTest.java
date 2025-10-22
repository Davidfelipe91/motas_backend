package com.dbc.motas.unit;

import com.dbc.motas.domain.dto.common.PageResponseDTO;
import com.dbc.motas.domain.dto.medical_care.CreateMedicalCareDTO;
import com.dbc.motas.domain.dto.medical_care.MedicalCareDTO;
import com.dbc.motas.domain.dto.medical_care.UpdateMedicalCareDTO;
import com.dbc.motas.domain.dto.medical_record.MedicalRecordDTO;
import com.dbc.motas.domain.dto.pet.PetDTO;
import com.dbc.motas.domain.dto.veterinarian.VeterinarianDTO;
import com.dbc.motas.domain.enums.Specie;
import com.dbc.motas.domain.repository.MedicalCareRepository;
import com.dbc.motas.domain.service.MedicalCareService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class MedicalCareUnitTest {
    private MedicalCareRepository medicalCareRepository;
    private MedicalCareService medicalCareService;

    @BeforeEach
    void setUp() {
        medicalCareRepository = Mockito.mock(MedicalCareRepository.class);
        medicalCareService = new MedicalCareService(medicalCareRepository);
    }


    @Test
    void testGetAll() {
        PetDTO pet = new PetDTO(1, "Firulais", 3, Specie.CANINE, "Beagle");
        VeterinarianDTO vet = new VeterinarianDTO(1, 12345, "1001", "Carlos", "Mendoza", "carlos@motas.com", "555-1234", "Calle Luna");
        MedicalRecordDTO record = new MedicalRecordDTO(1, "Healthy", pet);

        MedicalCareDTO mc1 = new MedicalCareDTO(1, LocalDateTime.now(), "Flu", "Antibiotics", "No issues", vet, pet, record);
        MedicalCareDTO mc2 = new MedicalCareDTO(2, LocalDateTime.now(), "Injury", "Bandage", "Healed", vet, pet, record);

        PageResponseDTO<MedicalCareDTO> mockPage = new PageResponseDTO<>(
                List.of(mc1, mc2),
                0,
                10,
                2,
                1,
                true
        );

        when(medicalCareRepository.getAll(0, 10)).thenReturn(mockPage);

        PageResponseDTO<MedicalCareDTO> result = medicalCareService.getAll();

        assertNotNull(result);
        assertEquals(2, result.content().size());
        assertEquals("Flu", result.content().get(0).diagnosis());
        verify(medicalCareRepository, times(1)).getAll(0, 10);
    }

    @Test
    void testGetById() {
        PetDTO pet = new PetDTO(1, "Luna", 2, Specie.FELINE, "Persa");
        VeterinarianDTO vet = new VeterinarianDTO(2, 98765, "2002", "María", "Gómez", "maria@motas.com", "555-5678", "Calle Sol");
        MedicalRecordDTO record = new MedicalRecordDTO(3, "Sin antecedentes", pet);

        MedicalCareDTO mc = new MedicalCareDTO(5, LocalDateTime.now(), "Alergia", "Antihistamínico", "Control mensual", vet, pet, record);

        when(medicalCareRepository.getById(5)).thenReturn(mc);

        MedicalCareDTO result = medicalCareService.getById(5);

        assertNotNull(result);
        assertEquals("Alergia", result.diagnosis());
        assertEquals("María", result.veterinarian().firstName());
        verify(medicalCareRepository, times(1)).getById(5);
    }

    @Test
    void testCreate() {
        CreateMedicalCareDTO createDTO = new CreateMedicalCareDTO(
                LocalDateTime.of(2025, 10, 21, 10, 0),
                "Otitis",
                "Antibiótico tópico",
                "Revisión en 7 días",
                1,
                2,
                3
        );

        VeterinarianDTO vet = new VeterinarianDTO(1, 11111, "123", "Laura", "Pérez", "laura@motas.com", "555-0000", "Av. Paz");
        PetDTO pet = new PetDTO(2, "Rocky", 4, Specie.CANINE, "Labrador");
        MedicalRecordDTO record = new MedicalRecordDTO(3, "Otitis recurrente", pet);

        MedicalCareDTO createdDTO = new MedicalCareDTO(10, createDTO.date(), createDTO.diagnosis(), createDTO.treatment(), createDTO.notes(), vet, pet, record);

        when(medicalCareRepository.create(createDTO)).thenReturn(createdDTO);

        MedicalCareDTO result = medicalCareService.create(createDTO);

        assertNotNull(result);
        assertEquals(10, result.id());
        assertEquals("Otitis", result.diagnosis());
        verify(medicalCareRepository, times(1)).create(createDTO);
    }

    @Test
    void testUpdate() {
        UpdateMedicalCareDTO updateDTO = new UpdateMedicalCareDTO(
                LocalDateTime.of(2025, 10, 21, 12, 0),
                "Dermatitis",
                "Crema tópica",
                "Revisión en 5 días",
                1,
                2,
                3
        );

        VeterinarianDTO vet = new VeterinarianDTO(1, 22222, "321", "Andrés", "López", "andres@motas.com", "555-9999", "Av. Norte");
        PetDTO pet = new PetDTO(2, "Bobby", 2, Specie.CANINE, "Beagle");
        MedicalRecordDTO record = new MedicalRecordDTO(3, "Dermatitis previa", pet);

        MedicalCareDTO updatedDTO = new MedicalCareDTO(7, updateDTO.date(), updateDTO.diagnosis(), updateDTO.treatment(), updateDTO.notes(), vet, pet, record);

        when(medicalCareRepository.update(7, updateDTO)).thenReturn(updatedDTO);

        MedicalCareDTO result = medicalCareService.update(7, updateDTO);

        assertNotNull(result);
        assertEquals(7, result.id());
        assertEquals("Dermatitis", result.diagnosis());
        assertEquals("Andrés", result.veterinarian().firstName());
        verify(medicalCareRepository, times(1)).update(7, updateDTO);
    }

    @Test
    void testDelete() {
        doNothing().when(medicalCareRepository).delete(9);

        medicalCareService.delete(9);

        verify(medicalCareRepository, times(1)).delete(9);
    }

}
