package com.example.twitter_clone.models;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TwitterTweet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private TwitterUser user;

    private LocalDateTime createdAt;

    // Automatically set the creation timestamp before saving
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    // private String imageUrl;
    private String tweet;
    
    @ManyToMany
    private Set<TwitterUser> likes = new HashSet<>();

    @ManyToMany
    private Set<TwitterUser> dislikes = new HashSet<>();

    public int getLikesCount() {
        return likes.size();
    }

    public int getDislikesCount() {
        return dislikes.size();
    }
}
