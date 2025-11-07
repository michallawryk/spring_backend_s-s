package com.example.sales.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.Value;

@Entity
@Table(name = "users")
public class User {

    public User() {}

    public User(String username, String email, String passwordHash, String role) {
        this.username = username;
        this.email = email;
        this.passwordHash = passwordHash;
        this.role = role;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Getter @Setter
    @Column(nullable = false, unique = true)
    private String username;
    @Getter @Setter
    @Column(nullable = false, unique = true)
    private String email;
    @Getter @Setter
    @Column(name = "password_hash", nullable = false, unique = true)
    private String passwordHash;
    @Getter @Setter
    private String role = "USER";
}