package com.barath.spendy.controller;

import com.barath.spendy.dto.UserResponseDTO;
import com.barath.spendy.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

     private final UserService userService;

     public UserController(UserService userService) {
          this.userService = userService;
     }

     @PostMapping
     public ResponseEntity<UserResponseDTO> createUser(@RequestParam String username,
               @RequestParam String email,
               @RequestParam String password) {
          UserResponseDTO createdUser = userService.createUser(username, email, password);
          return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
     }

     @GetMapping
     public ResponseEntity<List<UserResponseDTO>> getAllUsers() {
          List<UserResponseDTO> users = userService.getAllUsers();
          return ResponseEntity.ok(users);
     }

     @GetMapping("/{id}")
     public ResponseEntity<UserResponseDTO> getUserById(@PathVariable Integer id) {
          UserResponseDTO user = userService.getUserById(id);
          return ResponseEntity.ok(user);
     }

     @DeleteMapping("/{id}")
     public ResponseEntity<Void> deleteUser(@PathVariable Integer id) {
          userService.deleteUser(id);
          return ResponseEntity.noContent().build();
     }
}
