package com.example.twitter_clone.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.twitter_clone.models.TwitterUser;
import com.example.twitter_clone.repository.TwitterUserRepo;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class MyTwitterUserService implements UserDetailsService {

    @Autowired
    private TwitterUserRepo repo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<TwitterUser> user = repo.findByUsername(username);
        if (user.isPresent()) {
            var userObj = user.get();
            // System.out.println(userObj.getUsername());
            // System.out.println(userObj.getPassword());
            return User.builder()
                    .username(userObj.getUsername())
                    .password(userObj.getPassword())
                    .build();
        } else {
            throw new UsernameNotFoundException(username);
        }
    }
}
