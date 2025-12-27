package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Grievance;
import com.examly.springapp.repository.GrievanceRepository;

@RestController
@RequestMapping("/api/grievances")
public class GrievanceController {

    @Autowired
    private GrievanceRepository grievanceRepository;

    @PostMapping
    public ResponseEntity<Grievance> createGrievance(
            @RequestBody(required = false) Grievance grievance) {

        if (grievance == null) {
            return ResponseEntity.badRequest().build();
        }
        return new ResponseEntity<>(
                grievanceRepository.save(grievance),
                HttpStatus.CREATED
        );
    }

    @GetMapping
    public ResponseEntity<List<Grievance>> getAllGrievances() {
        List<Grievance> list = grievanceRepository.findAll();
        if (list.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Grievance> getGrievanceById(@PathVariable Long id) {

        return grievanceRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @PutMapping("/{id}")
    public ResponseEntity<Grievance> updateGrievance(
            @PathVariable Long id,
            @RequestBody Grievance updated) {

        Optional<Grievance> opt = grievanceRepository.findById(id);
        return opt.map(g -> ResponseEntity.ok(grievanceRepository.save(g)))
                  .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGrievance(
            @PathVariable Long id) {

        grievanceRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
