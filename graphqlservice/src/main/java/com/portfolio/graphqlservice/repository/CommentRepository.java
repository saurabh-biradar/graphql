package com.portfolio.graphqlservice.repository;

import com.portfolio.graphqlservice.model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository extends JpaRepository<Comment, Long> {}

