package com.deloitte.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.deloitte.dto.Issue;
import com.deloitte.entity.Project;

public interface ProjectService {
	
	Project createProject(Project project);
	List<Project> getAllProjects();
	Project getProjectById(long projectId);
	Project updateProject(Project project);
	boolean deleteProject(long projectId);
	
	List<Project> getProjectByOwnerId(long ownerId);
	
	
	
	
	List<Issue> getIssuesByProjectId(long projectId);
}
