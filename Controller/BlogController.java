package com.pup.taguig.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.pup.taguig.DTO.BlogDetailResponseDTO;
import com.pup.taguig.DTO.BlogListResponseDTO;
import com.pup.taguig.DTO.BlogRequestDTO;
import com.pup.taguig.DTO.PageResponseDTO;
import com.pup.taguig.Service.BlogService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/blogs")
public class BlogController {

    @Autowired
    BlogService blogService;

    @GetMapping
    public ResponseEntity<PageResponseDTO<BlogListResponseDTO>> retrieveBlogs(
            @RequestParam(required = false) String q,
            @RequestParam(name = "author_id", required = false) Long authorId,
            @RequestParam(name = "category_id", required = false) Long categoryId,
            @RequestParam(name = "tag_id", required = false) Long tagId,
            @RequestParam(defaultValue = "1") int page) {

        return ResponseEntity.ok(blogService.retrieveBlogs(q, authorId, categoryId, tagId, page));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BlogDetailResponseDTO> retrieveBlogById(@PathVariable Long id) {
        return ResponseEntity.ok(blogService.retrieveBlogById(id));
    }

    @PostMapping
    public ResponseEntity<BlogDetailResponseDTO> addBlog(@Valid @RequestBody BlogRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(blogService.addBlog(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BlogDetailResponseDTO> updateBlog(@PathVariable Long id, @Valid @RequestBody BlogRequestDTO request) {
        return ResponseEntity.ok(blogService.updateBlog(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBlog(@PathVariable Long id) {
        blogService.deleteBlog(id);
        return ResponseEntity.noContent().build();
    }

}
