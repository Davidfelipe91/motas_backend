package com.dbc.motas.integration;

import com.dbc.motas.persistence.entity.PetEntity;
import com.dbc.motas.persistence.crud.CrudPetEntity;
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
public class PetIntegrationTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CrudPetEntity crudPetEntity;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setup() {
        crudPetEntity.deleteAll();
    }

    @Test
    void shouldReturnAllPets() throws Exception {
        PetEntity pet1 = new PetEntity();
        pet1.setName("Luna");
        pet1.setAge(2);
        pet1.setSpecies("FELINE");
        pet1.setBreed("Siamese");

        PetEntity pet2 = new PetEntity();
        pet2.setName("Rocky");
        pet2.setAge(4);
        pet2.setSpecies("CANINE");
        pet2.setBreed("Labrador");

        crudPetEntity.save(pet1);
        crudPetEntity.save(pet2);

        mockMvc.perform(get("/pets"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content", hasSize(2)))
                .andExpect(jsonPath("$.content[0].name", is("Luna")))
                .andExpect(jsonPath("$.content[1].name", is("Rocky")));
    }

    @Test
    void shouldGetPetById() throws Exception {
        PetEntity pet = new PetEntity();
        pet.setName("Milo");
        pet.setAge(1);
        pet.setSpecies("CANINE");
        pet.setBreed("Beagle");
        pet = crudPetEntity.save(pet);

        mockMvc.perform(get("/pets/" + pet.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name", is("Milo")))
                .andExpect(jsonPath("$.species", is("CANINE")));
    }

    @Test
    void shouldReturn404IfPetNotFound() throws Exception {
        mockMvc.perform(get("/pets/9999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldCreatePet() throws Exception {
        String newPetJson = """
                {
                    "name": "Toby",
                    "age": 3,
                    "species": "CANINE",
                    "breed": "Golden Retriever"
                }
                """;

        mockMvc.perform(post("/pets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(newPetJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name", is("Toby")))
                .andExpect(jsonPath("$.species", is("CANINE")));
    }

    @Test
    void shouldUpdatePet() throws Exception {
        PetEntity pet = new PetEntity();
        pet.setName("OldName");
        pet.setAge(2);
        pet.setSpecies("FELINE");
        pet.setBreed("Persian");
        pet = crudPetEntity.save(pet);

        String updateJson = """
                {
                    "name": "NewName",
                    "age": 3,
                    "species": "FELINE",
                    "breed": "Sphynx"
                }
                """;

        mockMvc.perform(patch("/pets/" + pet.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updateJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name", is("NewName")))
                .andExpect(jsonPath("$.breed", is("Sphynx")));
    }

    @Test
    void shouldDeletePet() throws Exception {
        PetEntity pet = new PetEntity();
        pet.setName("DeleteMe");
        pet.setAge(5);
        pet.setSpecies("CANINE");
        pet.setBreed("Boxer");
        pet = crudPetEntity.save(pet);

        mockMvc.perform(delete("/pets/" + pet.getId()))
                .andExpect(status().isOk());

        mockMvc.perform(get("/pets/" + pet.getId()))
                .andExpect(status().isNotFound());
    }
}
