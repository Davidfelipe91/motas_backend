package com.dbc.motas.unit;

import com.dbc.motas.domain.dto.common.PageResponseDTO;
import com.dbc.motas.domain.dto.pet.CreatePetDTO;
import com.dbc.motas.domain.dto.pet.PetDTO;
import com.dbc.motas.domain.dto.pet.UpdatePetDTO;
import com.dbc.motas.domain.enums.Specie;
import com.dbc.motas.domain.repository.PetRepository;
import com.dbc.motas.domain.service.PetService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


public class PetUnitTests {
    private PetRepository petRepository;
    private PetService petService;

    @BeforeEach
    void setUp() {
        petRepository = Mockito.mock(PetRepository.class);
        petService = new PetService(petRepository);
    }

    @Test
    void testGetAll() {
        PetDTO pet1 = new PetDTO(1, "Luna", 3, Specie.CANINE, "Labrador");
        PetDTO pet2 = new PetDTO(2, "Max", 5, Specie.FELINE, "Persa");

        PageResponseDTO<PetDTO> mockPage = new PageResponseDTO<>(
                List.of(pet1, pet2),
                0,
                10,
                2,
                1,
                true
        );

        when(petRepository.getAll(0, 10)).thenReturn(mockPage);
        PageResponseDTO<PetDTO> result = petService.getAll();


        assertNotNull(result);
        assertEquals(2, result.content().size());
        assertEquals("Luna", result.content().get(0).name());
        assertTrue(result.last());
        assertEquals(1, result.totalPages());
        verify(petRepository, times(1)).getAll(0, 10);
    }

    @Test
    void testGetById() {
        PetDTO pet = new PetDTO(1, "Max", 2, Specie.CANINE, "Golden Retriever");

        when(petRepository.getById(1)).thenReturn(pet);

        PetDTO result = petService.getById(1);

        assertNotNull(result);
        assertEquals("Max", result.name());
        verify(petRepository, times(1)).getById(1);
    }

    @Test
    void testCreatePet() {
        CreatePetDTO createPetDTO = new CreatePetDTO("Luna", 1, Specie.FELINE, "Siamese");
        PetDTO savedPet = new PetDTO(10, "Luna", 1, Specie.FELINE, "Siamese");

        when(petRepository.create(createPetDTO)).thenReturn(savedPet);

        PetDTO result = petService.create(createPetDTO);

        assertNotNull(result);
        assertEquals("Luna", result.name());
        verify(petRepository, times(1)).create(createPetDTO);
    }

    @Test
    void testUpdatePet() {
        UpdatePetDTO updatePetDTO = new UpdatePetDTO("Nina", 3, Specie.CANINE, "Beagle");
        PetDTO updatedPet = new PetDTO(1, "Nina", 3, Specie.CANINE, "Beagle");

        when(petRepository.update(1, updatePetDTO)).thenReturn(updatedPet);

        PetDTO result = petService.update(1, updatePetDTO);

        assertNotNull(result);
        assertEquals("Beagle", result.breed());
        verify(petRepository, times(1)).update(1, updatePetDTO);
    }

    @Test
    void testDeletePet() {
        doNothing().when(petRepository).delete(1);
        petService.delete(1);
        verify(petRepository, times(1)).delete(1);
    }

}
