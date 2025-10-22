package com.dbc.motas.unit;

import com.dbc.motas.domain.dto.common.PageResponseDTO;
import com.dbc.motas.domain.dto.veterinarian.CreateVeterinarianDTO;
import com.dbc.motas.domain.dto.veterinarian.UpdateVeterinarianDTO;
import com.dbc.motas.domain.dto.veterinarian.VeterinarianDTO;
import com.dbc.motas.domain.repository.VeterinarianRepository;
import com.dbc.motas.domain.service.VeterinarianService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class VeterinarianUnitTest {
    private VeterinarianRepository veterinarianRepository;
    private VeterinarianService veterinarianService;

    @BeforeEach
    void setUp() {
        veterinarianRepository = Mockito.mock(VeterinarianRepository.class);
        veterinarianService = new VeterinarianService(veterinarianRepository);
    }

    @Test
    void testGetAll() {
        VeterinarianDTO v1 = new VeterinarianDTO(1, 123, "1001", "Carlos", "Mendoza", "carlos@motas.com", "555-1234", "Calle Luna 45");
        VeterinarianDTO v2 = new VeterinarianDTO(2, 456, "1002", "María", "Gómez", "maria@motas.com", "555-5678", "Calle Sol 89");

        PageResponseDTO<VeterinarianDTO> mockPage = new PageResponseDTO<>(
                List.of(v1, v2),
                0,
                10,
                2,
                1,
                true
        );

        when(veterinarianRepository.getAll(0, 10)).thenReturn(mockPage);
        PageResponseDTO<VeterinarianDTO> result = veterinarianService.getAll();

        assertNotNull(result);
        assertEquals(2, result.content().size());
        assertEquals("Carlos", result.content().get(0).firstName());
        assertTrue(result.last());
        assertEquals(1, result.totalPages());
        verify(veterinarianRepository, times(1)).getAll(0, 10);
    }

    @Test
    void testGetById() {
        VeterinarianDTO vet = new VeterinarianDTO(1, 1234, "DNI001", "Ana", "Gómez", "ana@mail.com", "555-123", "Calle Falsa 123");
        when(veterinarianRepository.getById(1)).thenReturn(vet);

        VeterinarianDTO result = veterinarianService.getById(1);

        assertNotNull(result);
        assertEquals("Ana", result.firstName());
        verify(veterinarianRepository, times(1)).getById(1);
    }

    @Test
    void testCreate() {
        CreateVeterinarianDTO createDTO = new CreateVeterinarianDTO(999, "DNI999", "Juan", "Pérez", "juan@mail.com", "1234", "Calle Luna");
        VeterinarianDTO saved = new VeterinarianDTO(5, 999, "DNI999", "Juan", "Pérez", "juan@mail.com", "1234", "Calle Luna");

        when(veterinarianRepository.create(createDTO)).thenReturn(saved);

        VeterinarianDTO result = veterinarianService.create(createDTO);

        assertNotNull(result);
        assertEquals("Juan", result.firstName());
        verify(veterinarianRepository, times(1)).create(createDTO);
    }

    @Test
    void testUpdate() {
        UpdateVeterinarianDTO updateDTO = new UpdateVeterinarianDTO(888, "DOC888", "Laura", "Santos", "laura@mail.com", "4444", "Av. Sol 45");
        VeterinarianDTO updated = new VeterinarianDTO(1, 888, "DOC888", "Laura", "Santos", "laura@mail.com", "4444", "Av. Sol 45");

        when(veterinarianRepository.update(1, updateDTO)).thenReturn(updated);

        VeterinarianDTO result = veterinarianService.update(1, updateDTO);

        assertNotNull(result);
        assertEquals("Laura", result.firstName());
        assertEquals("Av. Sol 45", result.address());
        verify(veterinarianRepository, times(1)).update(1, updateDTO);
    }

    @Test
    void testDelete() {
        doNothing().when(veterinarianRepository).delete(1);
        veterinarianService.delete(1);
        verify(veterinarianRepository, times(1)).delete(1);
    }
}
