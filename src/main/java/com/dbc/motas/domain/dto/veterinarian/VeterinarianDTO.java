package com.dbc.motas.domain.dto.veterinarian;

public record VeterinarianDTO(
        Integer id,
        Integer tp,
        String documentId,
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        String address
) {
}