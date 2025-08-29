package com.example.twitter_clone.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.twitter_clone.models.TwitterTweet;
import com.example.twitter_clone.models.TwitterUser;
import com.example.twitter_clone.repository.TwitterTweetRepo;
import com.example.twitter_clone.service.LoginService;
import com.example.twitter_clone.service.TwitterTweetService;
import com.example.twitter_clone.service.TwitterUserService;

@Controller
public class HomeController {

    @Autowired
    private LoginService loginService;

    @Autowired
    private TwitterUserService twitterUserService;

    @Autowired
    private TwitterTweetService tweetService;

    @Autowired
    private TwitterTweetRepo tweetRepo;

    // Authentication auth = SecurityContextHolder.getContext().getAuthentication();
    // String loggedInUname = auth.getName();
    // TwitterUser loggedInUser = twitterUserService.loadUser(loggedInUname);

    @GetMapping(value={"/", "/home", "/index"})
    public String renderHome(Model model) {
        boolean loggedIn = loginService.isUserLoggedIn();
        String uname;

        if (loggedIn) {

            // To display the username in the home page
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            uname = auth.getName();
            TwitterUser user = twitterUserService.loadUser(uname);
            model.addAttribute("uname", uname);
            // System.out.println(uname);

            // Loading the logged in user based on his username
            // System.out.println(twitterUserService.loadUser(uname));

            // To display all the tweets in the home page
            model.addAttribute("tweets", tweetRepo.findAll().reversed());
            model.addAttribute("user", user);
        }
        return "index";
    }

    @GetMapping(value="/make/tweet")
    public String renderTweetForm(Model model) {
        model.addAttribute("tweet", new TwitterTweet());

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String loggedInUname = auth.getName();
        TwitterUser loggedInUser = twitterUserService.loadUser(loggedInUname);
        model.addAttribute("user", loggedInUser);
        // System.out.println("GET request is hit, empty form is loaded");
        return "tweetForm";
    }

    @PostMapping(value="/make/tweet")
    public String makeTweet(@RequestParam("tweetContent") String content) {
        TwitterTweet tweet = new TwitterTweet();
        tweet.setTweet(content);

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String uname = auth.getName();
        tweet.setUser(twitterUserService.loadUser(uname));

        tweetRepo.save(tweet);

        // System.out.println("POST request is hit, data is fetched from the frontend");
        return "redirect:/";
    }

    @GetMapping(value="/like/{id}")
    public String likeTweet(@PathVariable("id") Long tweetId, Model model) {
        TwitterTweet tweet = tweetService.loadTweetById(tweetId);
         
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String uname = auth.getName();

        if (!tweet.getUser().getUsername().equals(uname)) {
            TwitterUser user = twitterUserService.loadUser(uname);

            // Remove from dislikes if present
            tweet.getDislikes().remove(user);

            // Add to likes if not already liked
            if (!tweet.getLikes().contains(user)) {
                tweet.getLikes().add(user);
                tweetService.save(tweet);    // You should have a save method to persist
                System.out.println("Like is added to tweet " + tweet.getId() + " by @" + user.getUsername());
            }
        }
        else {
            // model.addAttribute("tweetLikeError", "You can't like your own tweets");
            // model.addAttribute("tweetLikeErrorTweetId", tweetId);
            System.out.println("User tried to like his own tweet");
        }

        return "redirect:/";
    }

    @GetMapping(value="/dislike/{id}")
    public String dislikeTweet(@PathVariable("id") Long tweetId, Model model) {
        TwitterTweet tweet = tweetService.loadTweetById(tweetId);
         
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String uname = auth.getName();

        if (!tweet.getUser().getUsername().equals(uname)) {
            TwitterUser user = twitterUserService.loadUser(uname);

            // Remove from likes if present
            tweet.getLikes().remove(user);

            // Add to dislikes if not already liked
            if (!tweet.getDislikes().contains(user)) {
                tweet.getDislikes().add(user);
                tweetService.save(tweet);    // You should have a save method to persist
                System.out.println("Dislike is added to tweet " + tweet.getId() + " by @" + user.getUsername());
            }
        }
        else {
            // model.addAttribute("tweetLikeError", "You can't like your own tweets");
            // model.addAttribute("tweetLikeErrorTweetId", tweetId);
            System.out.println("User tried to dislike his own tweet");
        }

        return "redirect:/";
    }

    @GetMapping(value="/edit/tweet/{id}")
    public String editTweetForm(@PathVariable Long id, Model model) {
        TwitterTweet tweet = tweetService.loadTweetById(id);
        model.addAttribute("tweet", tweet);

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String uname = auth.getName();

        if (!tweet.getUser().getUsername().equals(uname)) {
            // model.addAttribute("editError", "You can't edit other's tweets")
            System.out.println("@" + uname + " tried to edit " + tweet.getUser().getUsername() + "'s post");
            return "redirect:/display/tweet/" + id;
        }

        TwitterUser loggedInUser = twitterUserService.loadUser(uname);
        model.addAttribute("user", loggedInUser);

        return "editTweet";
    }

    @PostMapping(value="/edit/tweet/{id}")
    public String editTweet(@PathVariable Long id, @RequestParam String tweetContent, Model model) {
        TwitterTweet tweet = tweetService.loadTweetById(id);
        tweet.setTweet(tweetContent);
        tweetService.save(tweet);
        System.out.println("Content is edited");

        return "redirect:/";
    }

    @GetMapping(value="/display/tweet/{id}")
    public String displayTweet(@PathVariable Long id, Model model) {
        TwitterTweet tweet = tweetService.loadTweetById(id);
        model.addAttribute("tweet", tweet);

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String loggedInUname = auth.getName();
        TwitterUser loggedInUser = twitterUserService.loadUser(loggedInUname);
        model.addAttribute("user", loggedInUser);

        return "singleTweet";
    }

    @GetMapping(value="/profile")
    public String showProfile(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String uname = auth.getName();
        TwitterUser user = twitterUserService.loadUser(uname);
        model.addAttribute("user", user);

        int tweetCount = tweetRepo.countByUser(user);
        model.addAttribute("tweetCount", tweetCount);

        return "profile";
    }

    @GetMapping(value="/delete/tweet/{id}")
    public String deleteTweet(@PathVariable Long id) {
        tweetService.deleteById(id);
        System.out.println("Delete request is hit");

        return "redirect:/";
    }
}
