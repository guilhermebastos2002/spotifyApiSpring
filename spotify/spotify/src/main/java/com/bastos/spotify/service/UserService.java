package com.bastos.spotify.service;

import com.bastos.spotify.domain.User;
import com.bastos.spotify.dto.UserResponse;
import com.bastos.spotify.exception.UserNotFoundException;
import com.bastos.spotify.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {


    private final UserRepository userRepository;
    private List<User> usuarios = new ArrayList<>();

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserResponse> findAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(user -> new UserResponse(user.getName(), user.getEmail(), user.getPlaylist()))
                .toList();
    }

    public UserResponse findUserById(int userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException());

        return new UserResponse(user.getName(), user.getEmail(), user.getPlaylist());

    }

    public String registerUser(@RequestBody User user) {
        userRepository.save(user);
        return "Usuário cadastrado com sucesso!";
    }
}
