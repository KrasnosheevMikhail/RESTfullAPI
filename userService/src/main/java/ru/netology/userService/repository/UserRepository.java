package ru.netology.userService.repository;

import org.springframework.stereotype.Repository;
import ru.netology.userService.model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class UserRepository {

    private final Map<Integer, User> userRepository = new ConcurrentHashMap<>();

    public UserRepository() {
        repositoryInit();
    }

    public Optional<User> getUserById(int id) {
        return Optional.ofNullable(userRepository.get(id));
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(userRepository.values());
    }

    private void repositoryInit() {
        User user1 = new User(1, "Иван Иванович Иванов", "Воронеж, ул. Мира, д.1",
                "211-22-33", "III@ya.ru");
        User user2 = new User(2, "Петров Петр Петрович", "Воронеж, ул. Мира, д.2",
                "222-33-44", "PPP@ya.ru");
        User user3 = new User(3, "Михайлов Михаил Михайлович", "Воронеж, ул. Мира, д.3",
                "233-44-55", "MMM@ya.ru");
        userRepository.put(1, user1);
        userRepository.put(2, user2);
        userRepository.put(3, user3);

    }
}
