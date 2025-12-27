package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.GrievanceCategory;

public interface GrievanceCategoryService {
    GrievanceCategory save(GrievanceCategory category);
    List<GrievanceCategory> getAll();
    GrievanceCategory getById(Long id);
}
