package ru.netology.userService.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import ru.netology.userService.model.User;
import ru.netology.userService.repository.UserRepository;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@Service
public class UserService {
    private final UserRepository userRepository;

    public Optional<User> getUserById(int id) {
        return getUserById(id);
    }

    public List<User> getAllUsers() {
        return userRepository.getAllUsers();
    }
}
