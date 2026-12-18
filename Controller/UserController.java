package com.pup.taguig.Controller;

import java.util.List;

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

import com.pup.taguig.DTO.OptionDTO;
import com.pup.taguig.DTO.PageResponseDTO;
import com.pup.taguig.DTO.UserRequestDTO;
import com.pup.taguig.DTO.UserResponseDTO;
import com.pup.taguig.Service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    UserService userService;

    @GetMapping
    public ResponseEntity<PageResponseDTO<UserResponseDTO>> retrieveUsers(
            @RequestParam(required = false) String q,
            @RequestParam(name = "status_id", required = false) Long statusId,
            @RequestParam(defaultValue = "1") int page) {

        return ResponseEntity.ok(userService.retrieveUsers(q, statusId, page));
    }

    @GetMapping("/options")
    public ResponseEntity<List<OptionDTO>> retrieveUserOptions() {
        return ResponseEntity.ok(userService.retrieveUserOptions());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> retrieveUserById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.retrieveUserById(id));
    }

    @PostMapping
    public ResponseEntity<UserResponseDTO> addUser(@Valid @RequestBody UserRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.addUser(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDTO> updateUser(@PathVariable Long id, @Valid @RequestBody UserRequestDTO request) {
        return ResponseEntity.ok(userService.updateUser(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

}
