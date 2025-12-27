package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.GrievanceCategory;
import com.examly.springapp.repository.GrievanceCategoryRepository;

@RestController
@RequestMapping("/api/grievance-categories")
public class GrievanceCategoryController {

    @Autowired
    private GrievanceCategoryRepository repo;

    @PostMapping
    public ResponseEntity<GrievanceCategory> addCategory(
            @RequestBody GrievanceCategory category) {
        return new ResponseEntity<>(repo.save(category), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<GrievanceCategory>> getAllCategories() {
        return ResponseEntity.ok(repo.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GrievanceCategory> getCategoryById(
            @PathVariable Long id) {

        Optional<GrievanceCategory> cat = repo.findById(id);
        return cat.map(ResponseEntity::ok)
                  .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<GrievanceCategory> updateCategory(
            @PathVariable Long id,
            @RequestBody GrievanceCategory updated) {

        Optional<GrievanceCategory> opt = repo.findById(id);
        if (opt.isPresent()) {
            GrievanceCategory c = opt.get();
            c.setCategoryName(updated.getCategoryName());
            c.setDescription(updated.getDescription());
            return ResponseEntity.ok(repo.save(c));
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/search/{keyword}")
    public ResponseEntity<List<GrievanceCategory>> search(
            @PathVariable String keyword) {

        return ResponseEntity.ok(
                repo.findByCategoryNameContainingIgnoreCase(keyword)
        );
    }
}
