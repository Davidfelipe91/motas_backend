package com.dbc.motas.integration;

import com.dbc.motas.persistence.crud.CrudVeterinarian;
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

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class VeterinarianIntegrationTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CrudVeterinarian crudVeterinarian;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setup() {
        crudVeterinarian.deleteAll();
    }

    @Test
    void shouldReturnAllVeterinarians() throws Exception {
        VeterinarianEntity vet = new VeterinarianEntity();
        vet.setTp(123);
        vet.setDocumentId("DOC123");
        vet.setFirstName("John");
        vet.setLastName("Doe");
        vet.setEmail("john.doe@example.com");
        vet.setPhoneNumber("555-1234");
        vet.setAddress("123 Main St");
        crudVeterinarian.save(vet);

        mockMvc.perform(get("/veterinarians"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content", hasSize(greaterThanOrEqualTo(1))))
                .andExpect(jsonPath("$.content[0].firstName", is("John")));
    }

    @Test
    void shouldCreateVeterinarian() throws Exception {
        String json = """
                {
                    "tp": 456,
                    "documentId": "DOC456",
                    "firstName": "Alice",
                    "lastName": "Smith",
                    "email": "alice.smith@example.com",
                    "phoneNumber": "555-5678",
                    "address": "456 Elm St"
                }
                """;

        mockMvc.perform(post("/veterinarians")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.firstName", is("Alice")))
                .andExpect(jsonPath("$.lastName", is("Smith")))
                .andExpect(jsonPath("$.email", is("alice.smith@example.com")));
    }

    @Test
    void shouldGetVeterinarianById() throws Exception {
        VeterinarianEntity vet = new VeterinarianEntity();
        vet.setTp(789);
        vet.setDocumentId("DOC789");
        vet.setFirstName("Bob");
        vet.setLastName("Brown");
        vet.setEmail("bob.brown@example.com");
        vet.setPhoneNumber("555-7890");
        vet.setAddress("789 Oak Ave");
        vet = crudVeterinarian.save(vet);

        mockMvc.perform(get("/veterinarians/" + vet.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName", is("Bob")))
                .andExpect(jsonPath("$.email", is("bob.brown@example.com")));
    }

    @Test
    void shouldReturn404WhenVeterinarianNotFound() throws Exception {
        mockMvc.perform(get("/veterinarians/99999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldUpdateVeterinarian() throws Exception {
        VeterinarianEntity vet = new VeterinarianEntity();
        vet.setTp(111);
        vet.setDocumentId("DOC111");
        vet.setFirstName("Charlie");
        vet.setLastName("Day");
        vet.setEmail("charlie.day@example.com");
        vet.setPhoneNumber("555-1111");
        vet.setAddress("111 Maple St");
        vet = crudVeterinarian.save(vet);

        String updatedJson = """
                {
                    "tp": 222,
                    "documentId": "DOC222",
                    "firstName": "Charles",
                    "lastName": "Day",
                    "email": "charles.day@example.com",
                    "phoneNumber": "555-2222",
                    "address": "222 Maple St"
                }
                """;

        mockMvc.perform(patch("/veterinarians/" + vet.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updatedJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName", is("Charles")))
                .andExpect(jsonPath("$.tp", is(222)));
    }

    @Test
    void shouldDeleteVeterinarian() throws Exception {
        VeterinarianEntity vet = new VeterinarianEntity();
        vet.setTp(333);
        vet.setDocumentId("DOC333");
        vet.setFirstName("Diana");
        vet.setLastName("Prince");
        vet.setEmail("diana.prince@example.com");
        vet.setPhoneNumber("555-3333");
        vet.setAddress("333 Justice Ln");
        vet = crudVeterinarian.save(vet);

        mockMvc.perform(delete("/veterinarians/" + vet.getId()))
                .andExpect(status().isOk());

        mockMvc.perform(get("/veterinarians/" + vet.getId()))
                .andExpect(status().isNotFound());
    }
}
