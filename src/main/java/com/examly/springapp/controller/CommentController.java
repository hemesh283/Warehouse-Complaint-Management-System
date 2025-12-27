package com.examly.springapp.controller;

import com.examly.springapp.model.Comment;
import com.examly.springapp.model.Grievance;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.CommentRepository;
import com.examly.springapp.repository.GrievanceRepository;
import com.examly.springapp.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comments")
public class CommentController {

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private GrievanceRepository grievanceRepository;

    @PostMapping
    public ResponseEntity<Comment> create(@RequestBody Comment comment) {

        User user = userRepository.findById(
                comment.getUser().getUserId()
        ).orElseThrow();

        Grievance grievance = grievanceRepository.findById(
                comment.getGrievance().getGrievanceId()
        ).orElseThrow();

        comment.setUser(user);
        comment.setGrievance(grievance);

        Comment saved = commentRepository.save(comment);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public List<Comment> getAll() {
        return commentRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Comment> getById(@PathVariable Long id) {
        return commentRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Comment> update(
            @PathVariable Long id,
            @RequestBody Comment updated) {

        Comment existing = commentRepository.findById(id).orElseThrow();

        existing.setContent(updated.getContent());
        existing.setIsInternal(updated.getIsInternal());

        return ResponseEntity.ok(commentRepository.save(existing));
    }
}
