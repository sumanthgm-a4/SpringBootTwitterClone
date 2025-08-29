package com.example.twitter_clone.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.twitter_clone.models.TwitterTweet;
import com.example.twitter_clone.repository.TwitterTweetRepo;

@Service
public class TwitterTweetService {

    @Autowired
    private TwitterTweetRepo tweetRepo;

    public TwitterTweet loadTweetById(Long tweetId) {
        Optional<TwitterTweet> optionalTweet = tweetRepo.findById(tweetId);

        if (optionalTweet.isPresent()) {
            TwitterTweet tweet = optionalTweet.get();
            return tweet;
        }
        else {
            return null;
        }
    }

    public void save(TwitterTweet tweet) {
        tweetRepo.save(tweet);
    }

    public void deleteById(Long id) {
        tweetRepo.deleteById(id);
    }
}
