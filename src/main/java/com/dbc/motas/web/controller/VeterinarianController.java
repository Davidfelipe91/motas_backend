package com.dbc.motas.web.controller;

import com.dbc.motas.domain.dto.common.PageResponseDTO;
import com.dbc.motas.domain.dto.veterinarian.CreateVeterinarianDTO;
import com.dbc.motas.domain.dto.veterinarian.UpdateVeterinarianDTO;
import com.dbc.motas.domain.dto.veterinarian.VeterinarianDTO;
import com.dbc.motas.domain.service.VeterinarianService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/veterinarians")
public class VeterinarianController {
    private final VeterinarianService veterinarianService;

    public VeterinarianController(VeterinarianService veterinarianService) {
        this.veterinarianService = veterinarianService;
    }

    @GetMapping()
    public ResponseEntity<PageResponseDTO<VeterinarianDTO>> getAll() {
        return ResponseEntity.ok(this.veterinarianService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<VeterinarianDTO> getById(@PathVariable Integer id) {
        VeterinarianDTO veterinarianDTO = this.veterinarianService.getById(id);
        if (veterinarianDTO == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(veterinarianDTO);
    }

    @PostMapping()
    public ResponseEntity<VeterinarianDTO> create(@RequestBody @Valid CreateVeterinarianDTO createVeterinarianDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(this.veterinarianService.create(createVeterinarianDTO));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<VeterinarianDTO> update(@PathVariable Integer id, @RequestBody @Valid UpdateVeterinarianDTO updateVeterinarianDTO) {
        return ResponseEntity.ok(this.veterinarianService.update(id, updateVeterinarianDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        this.veterinarianService.delete(id);
        return ResponseEntity.ok().build();
    }
}
