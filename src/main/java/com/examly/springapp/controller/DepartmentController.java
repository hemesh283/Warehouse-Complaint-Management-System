package com.examly.springapp.controller;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Department;
import com.examly.springapp.repository.DepartmentRepository;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    @Autowired
    private DepartmentRepository departmentRepository;

    @PostMapping
    public ResponseEntity<Department> addDepartment(
            @RequestBody Department department) {
        return new ResponseEntity<>(
                departmentRepository.save(department),
                HttpStatus.CREATED
        );
    }
 
    @GetMapping
    public ResponseEntity<List<Department>> getAllDepartments() {
        return ResponseEntity.ok(departmentRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Department> getDepartmentById(
            @PathVariable Long id) {

        Optional<Department> opt = departmentRepository.findById(id);
        return opt.map(ResponseEntity::ok)
                  .orElse(ResponseEntity.notFound().build());
    }

   
    @PutMapping("/{id}")
    public ResponseEntity<Department> updateDepartment(
            @PathVariable Long id,
            @RequestBody Department updatedDept) {

        Optional<Department> opt =
                departmentRepository.findById(id);

        if (opt.isPresent()) {
            Department dept = opt.get();
            dept.setDepartmentName(updatedDept.getDepartmentName());
            dept.setContactEmail(updatedDept.getContactEmail());
            dept.setContactPhone(updatedDept.getContactPhone()); 
            return ResponseEntity.ok(
                    departmentRepository.save(dept)
            );
        }

        return ResponseEntity.notFound().build();
    }
    @GetMapping("/page/{page}/{size}")
    public Page<Department> getDepartmentsWithPagination(
            @PathVariable int page,
            @PathVariable int size) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("departmentId").ascending()
        );

        return departmentRepository.findAll(pageable);
    }
}
