package com.sarthak.virality_engine.controller;

import com.sarthak.virality_engine.entity.Post;
import com.sarthak.virality_engine.entity.User;
import com.sarthak.virality_engine.repository.PostRepository;
import com.sarthak.virality_engine.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posts")
public class PostController {

    private final PostRepository postRepository;
    private final UserRepository userRepository;

    public PostController(PostRepository postRepository,
                          UserRepository userRepository) {
        this.postRepository = postRepository;
        this.userRepository = userRepository;
    }

    // CREATE POST FOR USER
    @PostMapping("/user/{userId}")
    public Post createPost(@PathVariable Long userId,
                           @RequestBody Post post) {

        User user = userRepository.findById(userId).orElse(null);

        if (user == null) {
            return null;
        }

        post.setUser(user);

        double score = post.getLikes() * 0.5;
        post.setViralScore(score);

        return postRepository.save(post);
    }

    // GET ALL POSTS
    @GetMapping
    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }

    @GetMapping("/trending")
    public List<Post> getTrendingPosts() {
        return postRepository.findTop5ByOrderByViralScoreDesc();
    }

    // GET POST BY ID
    @GetMapping("/{id}")
    public Post getPostById(@PathVariable Long id) {
        return postRepository.findById(id).orElse(null);
    }

    // LIKE POST
    @PatchMapping("/{id}/like")
    public Post likePost(@PathVariable Long id) {

        Post post = postRepository.findById(id).orElse(null);

        if (post == null) {
            return null;
        }

        post.setLikes(post.getLikes() + 1);

        double score = post.getLikes() * 0.5;
        post.setViralScore(score);

        return postRepository.save(post);
    }

    // DELETE POST
    @DeleteMapping("/{id}")
    public String deletePost(@PathVariable Long id) {
        postRepository.deleteById(id);
        return "Post deleted successfully";
    }
}