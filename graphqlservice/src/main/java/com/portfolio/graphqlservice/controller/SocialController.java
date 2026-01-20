package com.portfolio.graphqlservice.controller;

import com.portfolio.graphqlservice.model.Comment;
import com.portfolio.graphqlservice.model.Post;
import com.portfolio.graphqlservice.model.User;
import com.portfolio.graphqlservice.repository.CommentRepository;
import com.portfolio.graphqlservice.repository.PostRepository;
import com.portfolio.graphqlservice.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

//http://localhost:8080/graphql

@Controller
public class SocialController {

    @Autowired private UserRepository userRepository;
    @Autowired private PostRepository postRepository;
    @Autowired private CommentRepository commentRepository;

    // --- QUERY ---
    @QueryMapping
    public List<User> findAllUsers() {
        return userRepository.findAll();
    }

    // --- MUTATIONS ---
    @MutationMapping
    public User createUser(@Argument String username, @Argument String email) {
        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        return userRepository.save(user);
    }

    @MutationMapping
    public Post createPost(@Argument String title, @Argument String content, @Argument Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Post post = new Post();
        post.setTitle(title);
        post.setContent(content);
        post.setUser(user);
        return postRepository.save(post);
    }

    @MutationMapping
    public Comment addComment(@Argument String text, @Argument Long postId) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        Comment comment = new Comment();
        comment.setText(text);
        comment.setPost(post);
        return commentRepository.save(comment);
    }
}