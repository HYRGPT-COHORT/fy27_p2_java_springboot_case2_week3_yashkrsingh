package com.deloitte.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.dto.Issue;
import com.deloitte.dto.LoginDto;
import com.deloitte.entity.User;
import com.deloitte.service.UserService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/users")
@Slf4j
public class UserController {
	
	@Autowired
	UserService userService;
	
	@GetMapping("")
	public ResponseEntity<List<User>> getAllUsers() {
		List<User> users = userService.getAllUsers();
		if (users.isEmpty()) {
			log.info("No users found");
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
		}
		log.info("Fetched all users: {}", users);
		return ResponseEntity.status(HttpStatus.OK).body(users);
	}
	
	@PostMapping("")
	public ResponseEntity<User> signup(User user) {
		User savedUser = userService.createUser(user);
		log.info("Created user: {}", savedUser);
		return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
	}
	
	@PostMapping("/login")
	public ResponseEntity<User> login(LoginDto loginDto) {
		User fetchUser = userService.loginUser(loginDto.getEmail(), loginDto.getPassword());
		log.info("User logged in: {}", fetchUser);
		return ResponseEntity.status(HttpStatus.OK).body(fetchUser);
	}
	
	@GetMapping("/{userId}")
	public ResponseEntity<User> getUserById(@PathVariable long userId) {
		User user = userService.getUserById(userId);
		log.info("Fetched user by id {}: {}", userId, user);
		return ResponseEntity.status(HttpStatus.OK).body(user);
	}
	
	@GetMapping("{userId}/issues")
	public ResponseEntity<List<Issue>> getIssuesByUserId(@PathVariable long userId) {
		List<Issue> issues = userService.getIssuesByUserId(userId);
		if (issues.isEmpty()) {
			log.info("No issues found for user id {}", userId);
			return ResponseEntity.noContent().build();
		}
		log.info("Fetched issues by user id {}: {}", userId, issues);
		return ResponseEntity.ok(issues);
	}
	
}
