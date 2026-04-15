package com.example.ema_zadachi_4.model;

import java.time.LocalDate;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "users")

public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "email", nullable = false, unique = true, length = 150)
    private String email;

    @Column(name = "date_added", nullable = false)
    private LocalDate dateAdded;

    public User(String name, String email, LocalDate dateAdded) {
        this.name = name;
        this.email = email;
        this.dateAdded = dateAdded;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", dateAdded=" + dateAdded +
                '}';
    }
}


