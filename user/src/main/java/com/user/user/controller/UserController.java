package com.user.user.controller;

import com.user.user.dto.UserDTO;
import com.user.user.dto.UserRequest;
import com.user.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile; // Add this import
import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<UserDTO> createUser(@ModelAttribute UserRequest userRequest) {
        try {
            UserDTO createdUser = userService.createUser(userRequest);
            return ResponseEntity.ok(createdUser);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{userId}")
    public ResponseEntity<UserDTO> updateUser(
            @PathVariable Long userId,
            @ModelAttribute UserRequest userRequest) {
        try {
            UserDTO updatedUser = userService.updateUser(userId, userRequest);
            return ResponseEntity.ok(updatedUser);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/{userId}")
    public ResponseEntity<UserDTO> getUser(@PathVariable Long userId) {
        try {
            UserDTO user = userService.getUserById(userId);
            return ResponseEntity.ok(user);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping
    public ResponseEntity<List<UserDTO>> getAllUsers() {
        List<UserDTO> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long userId) {
        try {
            userService.deleteUser(userId);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Keep separate endpoints for individual operations if needed
    @PostMapping("/{userId}/photo")
    public ResponseEntity<UserDTO> uploadPhoto(
            @PathVariable Long userId,
            @RequestParam("photo") MultipartFile photo) { // Now MultipartFile is imported
        try {
            UserDTO updatedUser = userService.uploadUserPhoto(userId, photo);
            return ResponseEntity.ok(updatedUser);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/{userId}/documents")
    public ResponseEntity<UserDTO> addDocument(
            @PathVariable Long userId,
            @RequestParam("document") MultipartFile document, // Now MultipartFile is imported
            @RequestParam("docType") String docType) {
        try {
            UserDTO updatedUser = userService.addUserDocument(userId, document, docType);
            return ResponseEntity.ok(updatedUser);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("/{userId}/documents/{docId}")
    public ResponseEntity<Void> removeDocument(
            @PathVariable Long userId,
            @PathVariable Long docId) {
        try {
            userService.removeUserDocument(userId, docId);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}