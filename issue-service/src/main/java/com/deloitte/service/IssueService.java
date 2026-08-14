package com.deloitte.service;

import java.util.List;


import com.deloitte.entity.Issue;

public interface IssueService {
	
	Issue createIssue(Issue issue);
	List<Issue> getAllIssues();
	Issue getIssueById(long issueId);
	Issue updateIssue(long issueId, Issue issue);
	
	List<Issue> getIssuesByOwnerId(long ownerId);
	
	List<Issue> getIssuesByAssigneeId(long assigneeId);
	List<Issue> getIssuesByProjectId(long projectId);
	
}
