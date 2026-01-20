package com.portfolio.graphqlservice.repository;

import com.portfolio.graphqlservice.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post, Long> {}
