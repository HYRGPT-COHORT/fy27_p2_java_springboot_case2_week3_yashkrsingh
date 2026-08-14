package com.deloitte.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deloitte.entity.Issue;
import com.deloitte.exception.IssueNotFoundException;
import com.deloitte.repository.IssueRepository;

@Service
public class IssueServiceImpl implements IssueService {

	@Autowired
	IssueRepository issueRepository;
	
	
	@Override
	public Issue createIssue(Issue issue) {
		return issueRepository.save(issue);
	}

	@Override
	public List<Issue> getAllIssues() {
		return issueRepository.findAll();
	}

	@Override
	public Issue getIssueById(long issueId) {
		Issue issue = issueRepository.findById(issueId).orElse(null);
		if (issue == null) {
			throw new IssueNotFoundException("Issue not found with id: " + issueId);
		}
		return issue;
	}

	@Override
	public Issue updateIssue(long issueId, Issue issue) {
		Issue existingIssue = issueRepository.findById(issueId).orElse(null);
		if (existingIssue == null) {
			throw new IssueNotFoundException("Issue not found with id: " + issueId);
		}
		return issueRepository.save(issue);
	}

	@Override
	public List<Issue> getIssuesByAssigneeId(long assigneeId) {
		return issueRepository.findByAssignee(assigneeId);
	}

	@Override
	public List<Issue> getIssuesByProjectId(long projectId) {
		
		return issueRepository.findByProject(projectId);
	}

	@Override
	public List<Issue> getIssuesByOwnerId(long ownerId) {
		
		return issueRepository.findByCreatedBy(ownerId);
	}

}
