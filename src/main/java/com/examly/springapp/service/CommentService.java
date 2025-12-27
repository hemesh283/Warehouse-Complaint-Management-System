package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Comment;

public interface CommentService {
    Comment save(Comment comment);
    List<Comment> getAll();
    Comment getById(Long id);
}
