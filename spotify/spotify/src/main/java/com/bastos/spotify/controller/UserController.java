package com.bastos.spotify.controller;

import com.bastos.spotify.domain.User;
import com.bastos.spotify.dto.UserResponse;
import com.bastos.spotify.service.UserService;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<UserResponse> findAllUsers() {
        return userService.findAllUsers();
    }

    @GetMapping("/{id}")
    public UserResponse findById(@PathVariable int id) {
        return userService.findUserById(id);
    }

    @PostMapping
    public ResponseEntity<String> registerUser(@RequestBody User user) {
        userService.registerUser(user);
        return ResponseEntity.ok("Usuário criado com sucesso!");
    }
}
