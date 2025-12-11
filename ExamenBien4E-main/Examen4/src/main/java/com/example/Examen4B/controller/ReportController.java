package com.example.Examen4B.controller;

import com.example.Examen4B.dto.CreateReportDTO;
import com.example.Examen4B.model.Report;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/report")


public class ReportController {
    private final ReportController service;

    private ReportController(ReportService service) {
        this.service = new ReportController(service);
    }

    //obtiene por su id
    @GetMapping(/"{id}")

    public ResponseEntity<Object> getById(@PathVariable("id") Long id) {
        return service.findById(id)
                .map(u -> ResponseEntity.ok((Object) u))
                .orElse(
                        ResponseEntity.status(HttpStatus.NOT_FOUND)
                                .body(Map.of("error", "reporte no encontrado"))
                );
    }

    //listar
    @GetMapping
    public List<Report> List(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search

    ){
        return service.findAll(page,size,search);
    }
    //crear report
    @PostMapping
    public ResponseEntity<Report> create(@RequestBody @Valid CreateReportDTO dto) {
        Report created=service.save(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);

    }
    //actualizar el reporte
    @PutMapping("/{id}")
    public ResponseEntity<Object>update(@PathVariable Long id,@RequestBody @Valid CreateReportDTO dto) {
        return service.update(id, dto)
                .map(u->ResponseEntity.ok((Object)u))
                .orElse(
                        ResponseEntity.status(HttpStatus.NOT_FOUND)
                                .body(Map.of("error","reporte no encontrado"))
                );
    }
    //eliminar reporte
    @DeleteMapping("/{id}")
    public ResponseEntity<Object> delete(@PathVariable Long id) {
        boolean deleted=service.delete(id);
        if(!deleted){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error","reporte no encontrado"));
        }
            return ResponseEntity.ok(Map.of("message","reporte eliminado"));
    }
}
