package com.deloitte.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.entity.Issue;
import com.deloitte.service.IssueService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/issues")
@Slf4j
public class IssueController {
	
	@Autowired
	private IssueService issueService;
	
	@GetMapping("")
	public ResponseEntity<List<Issue>> getAllIssues() {
		List<Issue> issues = issueService.getAllIssues();
		if (issues.isEmpty()) {
			return ResponseEntity.noContent().build();
		}
		log.info("Fetched all issues: {}", issues);
		return ResponseEntity.ok(issues);
	}
	
	@GetMapping("/{issueId}")
	public ResponseEntity<Issue> getIssueById(@PathVariable long issueId) {
		Issue issue = issueService.getIssueById(issueId);
		log.info("Fetched issue by id {}: {}", issueId, issue);
		return ResponseEntity.ok(issue);
	}
	
	@PostMapping("")
	public ResponseEntity<Issue> createIssue(Issue issue) {
		Issue createdIssue = issueService.createIssue(issue);
		log.info("Created issue: {}", createdIssue);
		return ResponseEntity.status(HttpStatus.CREATED).body(createdIssue);
	}
	
	@PutMapping("/{issueId}")
	public ResponseEntity<Issue> updateIssue(@PathVariable long issueId, Issue issue) {
		Issue updatedIssue = issueService.updateIssue(issueId, issue);
		log.info("Updated issue: {}", updatedIssue);
		return ResponseEntity.ok(updatedIssue);
	}
	
	@GetMapping("owner/{ownerId}")
	public ResponseEntity<List<Issue>> getIssuesByOwnerId(@PathVariable long ownerId) {
		List<Issue> issues = issueService.getIssuesByOwnerId(ownerId);
		if (issues.isEmpty()) {
			return ResponseEntity.noContent().build();
		}
		log.info("Fetched issues by owner id {}: {}", ownerId, issues);
		return ResponseEntity.ok(issues);
	}
	
	
	
	// INTER - SERVICE COMMUNICATION
	
	@GetMapping("/assignee/{assigneeId}")
	public ResponseEntity<List<Issue>> getIssuesByAssigneeId(@PathVariable long assigneeId) {
		List<Issue> issues = issueService.getIssuesByAssigneeId(assigneeId);
		if (issues.isEmpty()) {
			return ResponseEntity.noContent().build();
		}
		log.info("Fetched issues by assignee id {}: {}", assigneeId, issues);
		return ResponseEntity.ok(issues);
	}
	
	@GetMapping("/project/{projectId}")
	public ResponseEntity<List<Issue>> getIssuesByProjectId(@PathVariable long projectId) {
		List<Issue> issues = issueService.getIssuesByProjectId(projectId);
		if (issues.isEmpty()) {
			return ResponseEntity.noContent().build();
		}
		log.info("Fetched issues by project id {}: {}", projectId, issues);
		return ResponseEntity.ok(issues);
	}

}
