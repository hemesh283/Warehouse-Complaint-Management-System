package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Department;
import com.examly.springapp.repository.DepartmentRepository;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Override
    public Page<Department> getDepartmentsWithPagination(int page, int size) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("departmentId").ascending()   
        );

        return departmentRepository.findAll(pageable);
    }
}
