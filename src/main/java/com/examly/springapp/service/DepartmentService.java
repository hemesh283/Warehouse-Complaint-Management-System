package com.examly.springapp.service;

import org.springframework.data.domain.Page;

import com.examly.springapp.model.Department;

public interface DepartmentService {
    Page<Department> getDepartmentsWithPagination(int page, int size);
}
