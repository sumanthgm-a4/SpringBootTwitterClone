package com.example.twitter_clone.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.twitter_clone.models.TwitterUser;
import com.example.twitter_clone.repository.TwitterUserRepo;

@Controller
public class AuthController {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private TwitterUserRepo repo;

    @GetMapping(value="/login")
    public String renderLogin() {
        return "login";
    }

    @GetMapping(value="/signup")
    public String renderSignup(Model model) {
        model.addAttribute("user", new TwitterUser());
        return "signup";
    }

    @PostMapping(value="/signup")
    public String createUser(@ModelAttribute("user") TwitterUser user, 
                                @RequestParam("confirmPassword") String cpword,
                                Model model) {
        System.out.println("Username: " + user.getUsername()
                            + "\nPassword: " + user.getPassword()
                            + "\nConfirm Password: " + cpword);
        
        // Spring Boot does this automatically
        // AppUser user = new AppUser();
        // user.setUsername(request.getParameter("username"));  // from the input field
        // user.setPassword(request.getParameter("password"));  // from the input field

        if (!user.getPassword().equals(cpword)) {
            model.addAttribute("error", "Passwords do not match!");
            return "signup";
        }

        if (repo.existsByEmail(user.getEmail())) {
            model.addAttribute("error", "Email ID already exists!");
            return "signup";
        }

        if (repo.existsByUsername(user.getUsername())) {
            model.addAttribute("error", "Username already exists!");
            return "signup";
        }
    
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        repo.save(user);
    
        return "redirect:/login";
    }
}
