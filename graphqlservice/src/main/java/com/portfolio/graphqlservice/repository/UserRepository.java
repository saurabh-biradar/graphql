package com.portfolio.graphqlservice.repository;

import com.portfolio.graphqlservice.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {}
