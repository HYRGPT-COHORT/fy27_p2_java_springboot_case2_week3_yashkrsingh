package com.deloitte.service;

import java.util.List;

import com.deloitte.dto.Issue;
import com.deloitte.entity.User;

public interface UserService {
	
	List<User> getAllUsers();
	User createUser(User user);
	User loginUser(String email, String password);
	User getUserById(long userId);
	
	List<Issue> getIssuesByUserId(long userId);
}
