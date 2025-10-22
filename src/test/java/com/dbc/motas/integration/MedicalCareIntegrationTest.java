package com.dbc.motas.integration;

import com.dbc.motas.persistence.crud.CrudMedicalCare;
import com.dbc.motas.persistence.crud.CrudMedicalRecord;
import com.dbc.motas.persistence.crud.CrudPetEntity;
import com.dbc.motas.persistence.crud.CrudVeterinarian;
import com.dbc.motas.persistence.entity.MedicalCareEntity;
import com.dbc.motas.persistence.entity.MedicalRecordEntity;
import com.dbc.motas.persistence.entity.PetEntity;
import com.dbc.motas.persistence.entity.VeterinarianEntity;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class MedicalCareIntegrationTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CrudMedicalCare crudMedicalCare;

    @Autowired
    private CrudMedicalRecord crudMedicalRecord;

    @Autowired
    private CrudPetEntity crudPet;

    @Autowired
    private CrudVeterinarian crudVet;

    @Autowired
    private ObjectMapper objectMapper;

    private PetEntity pet;
    private VeterinarianEntity vet;
    private MedicalRecordEntity record;

    @BeforeEach
    void setup() {
        crudMedicalCare.deleteAll();
        crudMedicalRecord.deleteAll();
        crudVet.deleteAll();
        crudPet.deleteAll();

        pet = new PetEntity();
        pet.setName("Max");
        pet.setAge(4);
        pet.setSpecies("CANINE");
        pet.setBreed("Labrador");
        pet = crudPet.save(pet);

        vet = new VeterinarianEntity();
        vet.setFirstName("Ana");
        vet.setLastName("Pérez");
        vet.setDocumentId("12345");
        vet.setEmail("ana.perez@clinic.com");
        vet.setAddress("Calle 123");
        vet.setPhoneNumber("555-1234");
        vet.setTp(123);
        vet = crudVet.save(vet);

        record = new MedicalRecordEntity();
        record.setPet(pet);
        record.setPathologicalHistory("Healthy pet, regular checkups");
        record = crudMedicalRecord.save(record);
    }

    @Test
    void shouldReturnAllMedicalCares() throws Exception {
        MedicalCareEntity care1 = new MedicalCareEntity();
        care1.setDate(LocalDateTime.now());
        care1.setDiagnosis("Otitis");
        care1.setTreatment("Ear drops");
        care1.setNotes("Mild infection");
        care1.setVeterinarian(vet);
        care1.setPet(pet);
        care1.setMedicalRecord(record);

        MedicalCareEntity care2 = new MedicalCareEntity();
        care2.setDate(LocalDateTime.now());
        care2.setDiagnosis("Fracture");
        care2.setTreatment("Cast and rest");
        care2.setNotes("Left leg fracture");
        care2.setVeterinarian(vet);
        care2.setPet(pet);
        care2.setMedicalRecord(record);

        crudMedicalCare.save(care1);
        crudMedicalCare.save(care2);

        mockMvc.perform(get("/medical_cares"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content", hasSize(2)))
                .andExpect(jsonPath("$.content[0].diagnosis", is("Otitis")))
                .andExpect(jsonPath("$.content[1].diagnosis", is("Fracture")));
    }

    @Test
    void shouldGetMedicalCareById() throws Exception {
        MedicalCareEntity care = new MedicalCareEntity();
        care.setDate(LocalDateTime.now());
        care.setDiagnosis("Allergy");
        care.setTreatment("Antihistamines");
        care.setNotes("Seasonal reaction");
        care.setVeterinarian(vet);
        care.setPet(pet);
        care.setMedicalRecord(record);
        care = crudMedicalCare.save(care);

        mockMvc.perform(get("/medical_cares/" + care.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.diagnosis", is("Allergy")))
                .andExpect(jsonPath("$.treatment", is("Antihistamines")));
    }

    @Test
    void shouldReturn404IfMedicalCareNotFound() throws Exception {
        mockMvc.perform(get("/medical_cares/9999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldCreateMedicalCare() throws Exception {
        String newCareJson = String.format("""
                {
                    "date": "%s",
                    "diagnosis": "Infection",
                    "treatment": "Antibiotics",
                    "notes": "Minor wound",
                    "veterinarianId": %d,
                    "petId": %d,
                    "medicalRecordId": %d
                }
                """, LocalDateTime.now(), vet.getId(), pet.getId(), record.getId());

        mockMvc.perform(post("/medical_cares")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(newCareJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.diagnosis", is("Infection")))
                .andExpect(jsonPath("$.treatment", is("Antibiotics")));
    }

    @Test
    void shouldUpdateMedicalCare() throws Exception {
        MedicalCareEntity care = new MedicalCareEntity();
        care.setDate(LocalDateTime.now());
        care.setDiagnosis("Dermatitis");
        care.setTreatment("Ointment");
        care.setNotes("Mild irritation");
        care.setVeterinarian(vet);
        care.setPet(pet);
        care.setMedicalRecord(record);
        care = crudMedicalCare.save(care);

        String updateJson = """
                {
                    "diagnosis": "Severe Dermatitis",
                    "treatment": "Stronger ointment",
                    "notes": "Recheck in 10 days"
                }
                """;

        mockMvc.perform(patch("/medical_cares/" + care.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updateJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.diagnosis", is("Severe Dermatitis")))
                .andExpect(jsonPath("$.notes", containsString("Recheck")));
    }

    @Test
    void shouldDeleteMedicalCare() throws Exception {
        MedicalCareEntity care = new MedicalCareEntity();
        care.setDate(LocalDateTime.now());
        care.setDiagnosis("Checkup");
        care.setTreatment("Routine exam");
        care.setNotes("All good");
        care.setVeterinarian(vet);
        care.setPet(pet);
        care.setMedicalRecord(record);
        care = crudMedicalCare.save(care);

        mockMvc.perform(delete("/medical_cares/" + care.getId()))
                .andExpect(status().isOk());

        mockMvc.perform(get("/medical_cares/" + care.getId()))
                .andExpect(status().isNotFound());
    }
}
