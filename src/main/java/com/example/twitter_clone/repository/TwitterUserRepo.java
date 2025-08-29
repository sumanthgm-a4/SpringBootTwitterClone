package com.example.twitter_clone.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.twitter_clone.models.TwitterUser;

public interface TwitterUserRepo extends JpaRepository<TwitterUser, Long>{
    Optional<TwitterUser> findByUsername(String username);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
}
