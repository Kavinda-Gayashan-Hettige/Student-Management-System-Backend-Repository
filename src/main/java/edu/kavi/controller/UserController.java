package edu.kavi.controller;

import edu.kavi.dto.RequestDto.UserRequest;
import edu.kavi.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public List<UserRequest> getAllUsers() {
        return userService.getAllUsers();
    }

    @PostMapping
    public UserRequest createUser(@RequestBody UserRequest userDto) {
        return userService.saveUser(userDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok("User deleted successfully!");
    }
}