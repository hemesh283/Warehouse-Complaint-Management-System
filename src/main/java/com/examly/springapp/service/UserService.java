package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.User;

public interface UserService {
    User save(User user);
    List<User> getAll();
    User getById(Long id);
}
