package com.example.ema_zadachi_4.repository;

import com.example.ema_zadachi_4.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}