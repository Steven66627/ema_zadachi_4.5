package com.example.ema_zadachi_4.service;

import jakarta.annotation.PostConstruct;
import com.example.ema_zadachi_4.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.ema_zadachi_4.repository.UserRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    @PostConstruct
    public void run() {
        User user1 = new User("Иван Иванов", "ivan@example.com", LocalDate.now());
        User user2 = new User("Петр Петров", "petr@example.com", LocalDate.now());
        User user3 = new User("Сидор Сидоров", "sidor@example.com", LocalDate.now());
        User user4 = new User("Анна Смирнова", "anna@example.com", LocalDate.now());

        addUser(user1);
        addUser(user2);
        addUser(user3);
        addUser(user4);

        deleteUser(1L);

        System.out.println(getUserId(2L));

        System.out.println(getAllUsers());

        updateUser(3L, user3);


    }

    public void addUser(User user) {
        userRepository.save(user);
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    public User getUserId(Long id) {
        return userRepository.findById(id).get();
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();}

    public void updateUser(Long id, User updatedUser) {
        Optional<User> optionalUser = userRepository.findById(id);
        if (optionalUser.isPresent()) {
            User user = optionalUser.get();
            user.setName(updatedUser.getName());
            user.setEmail(updatedUser.getEmail());
            user.setDateAdded(updatedUser.getDateAdded());
            userRepository.save(user);
        }
    }
    }


