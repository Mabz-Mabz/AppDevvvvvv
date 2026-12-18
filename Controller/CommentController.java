package com.pup.taguig.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pup.taguig.DTO.CommentRequestDTO;
import com.pup.taguig.DTO.CommentResponseDTO;
import com.pup.taguig.Service.CommentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class CommentController {

    @Autowired
    CommentService commentService;

    @GetMapping("/blogs/{blogId}/comments")
    public ResponseEntity<List<CommentResponseDTO>> retrieveComments(@PathVariable Long blogId) {
        return ResponseEntity.ok(commentService.retrieveComments(blogId));
    }

    @PostMapping("/blogs/{blogId}/comments")
    public ResponseEntity<CommentResponseDTO> addComment(@PathVariable Long blogId, @Valid @RequestBody CommentRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(commentService.addComment(blogId, request));
    }

    @DeleteMapping("/comments/{id}")
    public ResponseEntity<Void> deleteComment(@PathVariable Long id) {
        commentService.deleteComment(id);
        return ResponseEntity.noContent().build();
    }

}
