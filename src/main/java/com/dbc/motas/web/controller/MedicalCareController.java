package com.dbc.motas.web.controller;

import com.dbc.motas.domain.dto.common.PageResponseDTO;
import com.dbc.motas.domain.dto.medical_care.CreateMedicalCareDTO;
import com.dbc.motas.domain.dto.medical_care.MedicalCareDTO;
import com.dbc.motas.domain.dto.medical_care.UpdateMedicalCareDTO;
import com.dbc.motas.domain.service.MedicalCareService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/medical_cares")
public class MedicalCareController {
    private final MedicalCareService medicalCareService;

    public MedicalCareController(MedicalCareService medicalCareService) {
        this.medicalCareService = medicalCareService;
    }

    @GetMapping()
    public ResponseEntity<PageResponseDTO<MedicalCareDTO>> getAll() {
        return ResponseEntity.ok(this.medicalCareService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MedicalCareDTO> getById(@PathVariable Integer id) {
        MedicalCareDTO medicalCareDTO = this.medicalCareService.getById(id);
        if (medicalCareDTO == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(medicalCareDTO);
    }

    @PostMapping()
    public ResponseEntity<MedicalCareDTO> create(@RequestBody @Valid CreateMedicalCareDTO createMedicalCareDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(this.medicalCareService.create(createMedicalCareDTO));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<MedicalCareDTO> update(@PathVariable Integer id, @RequestBody @Valid UpdateMedicalCareDTO updateMedicalCareDTO) {
        return ResponseEntity.ok(this.medicalCareService.update(id, updateMedicalCareDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        this.medicalCareService.delete(id);
        return ResponseEntity.ok().build();
    }
}
