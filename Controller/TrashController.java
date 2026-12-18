package com.pup.taguig.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pup.taguig.DTO.BlogDetailResponseDTO;
import com.pup.taguig.DTO.TrashBlogDTO;
import com.pup.taguig.DTO.TrashUserDTO;
import com.pup.taguig.DTO.UserResponseDTO;
import com.pup.taguig.Service.TrashService;

@RestController
@RequestMapping("/api/trash")
public class TrashController {

    @Autowired
    TrashService trashService;

    @GetMapping("/users")
    public ResponseEntity<List<TrashUserDTO>> retrieveDeletedUsers() {
        return ResponseEntity.ok(trashService.retrieveDeletedUsers());
    }

    @GetMapping("/blogs")
    public ResponseEntity<List<TrashBlogDTO>> retrieveDeletedBlogs() {
        return ResponseEntity.ok(trashService.retrieveDeletedBlogs());
    }

    @PostMapping("/users/{id}/restore")
    public ResponseEntity<UserResponseDTO> restoreUser(@PathVariable Long id) {
        return ResponseEntity.ok(trashService.restoreUser(id));
    }

    @PostMapping("/blogs/{id}/restore")
    public ResponseEntity<BlogDetailResponseDTO> restoreBlog(@PathVariable Long id) {
        return ResponseEntity.ok(trashService.restoreBlog(id));
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<Void> deleteUserForever(@PathVariable Long id) {
        trashService.deleteUserForever(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/blogs/{id}")
    public ResponseEntity<Void> deleteBlogForever(@PathVariable Long id) {
        trashService.deleteBlogForever(id);
        return ResponseEntity.noContent().build();
    }

}
