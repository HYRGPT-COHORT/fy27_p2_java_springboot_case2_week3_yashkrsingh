package com.deloitte.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.deloitte.client.IssueFeign;
import com.deloitte.dto.Issue;
import com.deloitte.entity.User;
import com.deloitte.exception.UserNotFoundException;
import com.deloitte.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	UserRepository userRepository;
	
	@Autowired
	IssueFeign issueFeign;
	
	@Override
	public List<User> getAllUsers() {
		return userRepository.findAll();
	}

	@Override
	public User createUser(User user) {
		return userRepository.save(user);
	}

	@Override
	public User loginUser(String email, String password) {
		User user = userRepository.findByEmailAndPassword(email, password);
		if (user == null) {
			throw new UserNotFoundException("Invalid email or password");
		}
		return user;
	}

	@Override
	public User getUserById(long userId) {
		User user = userRepository.findById(userId).orElse(null);
		if (user == null) {
			throw new UserNotFoundException("User not found with id: " + userId);
		}
		return user;
	}

	
    // Inter - Service Communication (User Service -> Issue Service)
	@Override
	public List<Issue> getIssuesByUserId(long userId) {
		User user = userRepository.findById(userId).orElse(null);
		if (user == null) {
			throw new UserNotFoundException("User not found with id: " + userId);
		}
		ResponseEntity<List<Issue>> responseEntity = issueFeign.getIssuesByAssigneeId(userId);
		
		if (responseEntity.getStatusCode().is2xxSuccessful()) {
			return responseEntity.getBody();
		}
		return null;
	}

}
