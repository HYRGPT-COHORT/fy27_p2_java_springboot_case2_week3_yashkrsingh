package com.deloitte.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.client.IssueFeign;
import com.deloitte.dto.Issue;
import com.deloitte.entity.Project;
import com.deloitte.service.ProjectService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/projects")
@Slf4j
public class ProjectController {
	
	@Autowired
	ProjectService projectService;
	
	
	@GetMapping("")
	public ResponseEntity<List<Project>> getAllProjects() {
		List<Project> projects = projectService.getAllProjects();
		if (projects.isEmpty()) {
			log.info("No projects found");
			return ResponseEntity.noContent().build();
		}
		log.info("Fetched all projects: {}", projects);
		return ResponseEntity.ok(projects);
	}
	
	@GetMapping("/{projectId}")
	public ResponseEntity<Project> getProjectById(@PathVariable long projectId) {
		Project project = projectService.getProjectById(projectId);
		if (project == null) {
			log.info("Project with id {} not found", projectId);
			return ResponseEntity.notFound().build();
		}
		log.info("Fetched project by id {}: {}", projectId, project);
		return ResponseEntity.ok(project);
	}
	
	@PostMapping("")
	public ResponseEntity<Project> createProject(Project project) {
		Project createdProject = projectService.createProject(project);
		log.info("Created project: {}", createdProject);
		return ResponseEntity.status(HttpStatus.CREATED).body(createdProject);
	}
	
	@PutMapping("/{projectId}")
	public ResponseEntity<Project> updateProject(@PathVariable long projectId, Project project) {
		if (projectService.getProjectById(projectId) == null) {
			log.info("Project with id {} not found for update", projectId);
			return ResponseEntity.notFound().build();
		}
		Project updatedProject = projectService.updateProject(project);
		log.info("Updated project: {}", updatedProject);
		return ResponseEntity.ok(updatedProject);
	}
	
	@DeleteMapping("/{projectId}")
	public ResponseEntity<Void> deleteProject(@PathVariable long projectId) {
		if (projectService.getProjectById(projectId) == null) {
			log.info("Project with id {} not found for deletion", projectId);
			return ResponseEntity.notFound().build();
		}
		projectService.deleteProject(projectId);
		log.info("Deleted project with id: {}", projectId);
		return ResponseEntity.noContent().build();
	}
	
	@GetMapping("/owner/{ownerId}")
	public ResponseEntity<List<Project>> getProjectByOwnerId(@PathVariable long ownerId) {
		List<Project> projects = projectService.getProjectByOwnerId(ownerId);
		if (projects.isEmpty()) {
			log.info("No projects found for owner id {}", ownerId);
			return ResponseEntity.noContent().build();
		}
		log.info("Fetched projects by owner id {}: {}", ownerId, projects);
		return ResponseEntity.ok(projects);
	}
	
	
	@GetMapping("/{projectId}/issues")
	public ResponseEntity<List<Issue>> getIssuesByProjectId(@PathVariable long projectId) {
		List<Issue> response = projectService.getIssuesByProjectId(projectId);
		if (response.isEmpty()) {
			log.info("No issues found for project id {}", projectId);
			return ResponseEntity.noContent().build();
		}
		log.info("Fetched issues by project id {}: {}", projectId, response);
		return ResponseEntity.ok(response);
	}
}
