package com.dbc.motas.integration;

import com.dbc.motas.persistence.crud.CrudMedicalRecord;
import com.dbc.motas.persistence.crud.CrudPetEntity;
import com.dbc.motas.persistence.entity.MedicalRecordEntity;
import com.dbc.motas.persistence.entity.PetEntity;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class MedicalRecordIntegrationTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CrudMedicalRecord crudMedicalRecord;

    @Autowired
    private CrudPetEntity crudPetEntity;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setup() {
        crudMedicalRecord.deleteAll();
        crudPetEntity.deleteAll();
    }

    private PetEntity createPet() {
        PetEntity pet = new PetEntity();
        pet.setName("Firulais");
        pet.setAge(3);
        pet.setSpecies("CANINE");
        pet.setBreed("Labrador");
        return crudPetEntity.save(pet);
    }

    @Test
    void shouldReturnAllMedicalRecords() throws Exception {
        PetEntity pet = createPet();

        MedicalRecordEntity record = new MedicalRecordEntity();
        record.setPathologicalHistory("Healthy overall");
        record.setPet(pet);
        crudMedicalRecord.save(record);

        mockMvc.perform(get("/medical_records"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content", hasSize(greaterThanOrEqualTo(1))))
                .andExpect(jsonPath("$.content[0].pathologicalHistory", is("Healthy overall")));
    }

    @Test
    void shouldCreateMedicalRecord() throws Exception {
        PetEntity pet = createPet();

        String json = """
                {
                    "pathologicalHistory": "Previous allergy to antibiotics",
                    "petId": %d
                }
                """.formatted(pet.getId());

        mockMvc.perform(post("/medical_records")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.pathologicalHistory", is("Previous allergy to antibiotics")))
                .andExpect(jsonPath("$.pet.name", is("Firulais")));
    }

    @Test
    void shouldGetMedicalRecordById() throws Exception {
        PetEntity pet = createPet();

        MedicalRecordEntity record = new MedicalRecordEntity();
        record.setPathologicalHistory("Minor injuries history");
        record.setPet(pet);
        record = crudMedicalRecord.save(record);

        mockMvc.perform(get("/medical_records/" + record.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.pathologicalHistory", is("Minor injuries history")))
                .andExpect(jsonPath("$.pet.name", is("Firulais")));
    }

    @Test
    void shouldReturn404WhenMedicalRecordNotFound() throws Exception {
        mockMvc.perform(get("/medical_records/9999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldUpdateMedicalRecord() throws Exception {
        PetEntity pet = createPet();

        MedicalRecordEntity record = new MedicalRecordEntity();
        record.setPathologicalHistory("Old notes");
        record.setPet(pet);
        record = crudMedicalRecord.save(record);

        String updatedJson = """
                {
                    "pathologicalHistory": "Updated pathological notes",
                    "petId": %d
                }
                """.formatted(pet.getId());

        mockMvc.perform(patch("/medical_records/" + record.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updatedJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.pathologicalHistory", is("Updated pathological notes")));
    }

    @Test
    void shouldDeleteMedicalRecord() throws Exception {
        PetEntity pet = createPet();

        MedicalRecordEntity record = new MedicalRecordEntity();
        record.setPathologicalHistory("To be deleted");
        record.setPet(pet);
        record = crudMedicalRecord.save(record);

        mockMvc.perform(delete("/medical_records/" + record.getId()))
                .andExpect(status().isOk());

        mockMvc.perform(get("/medical_records/" + record.getId()))
                .andExpect(status().isNotFound());
    }
}
