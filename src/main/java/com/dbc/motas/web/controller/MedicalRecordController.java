package com.dbc.motas.web.controller;


import com.dbc.motas.domain.dto.common.PageResponseDTO;
import com.dbc.motas.domain.dto.medical_record.CreateMedicalRecordDTO;
import com.dbc.motas.domain.dto.medical_record.MedicalRecordDTO;
import com.dbc.motas.domain.dto.medical_record.UpdateMedicalRecordDTO;
import com.dbc.motas.domain.service.MedicalRecordService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/medical_records")
public class MedicalRecordController {
    private final MedicalRecordService medicalRecordService;

    public MedicalRecordController(MedicalRecordService medicalRecordService) {
        this.medicalRecordService = medicalRecordService;
    }

    @GetMapping()
    public ResponseEntity<PageResponseDTO<MedicalRecordDTO>> getAll() {
        return ResponseEntity.ok(this.medicalRecordService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MedicalRecordDTO> getById(@PathVariable Integer id) {
        MedicalRecordDTO petDTO = this.medicalRecordService.getById(id);
        if (petDTO == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(petDTO);
    }

    @PostMapping()
    public ResponseEntity<MedicalRecordDTO> create(@RequestBody @Valid CreateMedicalRecordDTO createMedicalRecordDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(this.medicalRecordService.create(createMedicalRecordDTO));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<MedicalRecordDTO> update(@PathVariable Integer id, @RequestBody @Valid UpdateMedicalRecordDTO updateMedicalRecordDTO) {
        return ResponseEntity.ok(this.medicalRecordService.update(id, updateMedicalRecordDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        this.medicalRecordService.delete(id);
        return ResponseEntity.ok().build();
    }
}
