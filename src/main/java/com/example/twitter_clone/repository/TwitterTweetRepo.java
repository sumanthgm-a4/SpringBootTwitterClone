package com.example.twitter_clone.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.twitter_clone.models.TwitterTweet;
import com.example.twitter_clone.models.TwitterUser;

public interface TwitterTweetRepo extends JpaRepository<TwitterTweet, Long> {
    public int countByUser(TwitterUser user);
}
