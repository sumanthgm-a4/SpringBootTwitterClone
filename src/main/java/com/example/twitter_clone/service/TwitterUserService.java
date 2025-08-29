package com.example.twitter_clone.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.twitter_clone.models.TwitterUser;
import com.example.twitter_clone.repository.TwitterUserRepo;

@Service
public class TwitterUserService {
    @Autowired
    private TwitterUserRepo repo;

    public TwitterUser loadUser(String username) {
        return repo.findByUsername(username)
                   .orElseThrow(() -> new RuntimeException("User not found with username: " + username));
    }
}
