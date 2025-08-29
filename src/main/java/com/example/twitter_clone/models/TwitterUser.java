package com.example.twitter_clone.models;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class TwitterUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-generate the ID with an auto-incrementing strategy
    private Long id;

    private String username;
    private String password;
    private String email;
    private String firstName;
    private String lastName;
    // private String profileImgUrl;

    private LocalDateTime createdAt;

    // Automatically set the creation timestamp before saving
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
