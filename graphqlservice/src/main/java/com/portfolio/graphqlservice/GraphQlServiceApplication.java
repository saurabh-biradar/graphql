package com.portfolio.graphqlservice;

import com.portfolio.graphqlservice.model.Comment;
import com.portfolio.graphqlservice.model.Post;
import com.portfolio.graphqlservice.model.User;
import com.portfolio.graphqlservice.repository.CommentRepository;
import com.portfolio.graphqlservice.repository.PostRepository;
import com.portfolio.graphqlservice.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GraphQlServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(GraphQlServiceApplication.class, args);
	}

	@Bean
	CommandLineRunner initData(UserRepository userRepo, PostRepository postRepo, CommentRepository commRepo) {
		return args -> {
			User user = userRepo.save(new User(null, "pune_lead", "pune@capgemini.com", null));
			Post post = postRepo.save(new Post(null, "Data Center Design", "Constructing Tier 4 DC", user, null));
			commRepo.save(new Comment(null, "Great planning on the WBS!", post));
		};
	}
}
