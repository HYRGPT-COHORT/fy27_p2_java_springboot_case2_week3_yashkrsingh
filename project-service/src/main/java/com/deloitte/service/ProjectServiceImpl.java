package com.deloitte.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.deloitte.client.IssueFeign;
import com.deloitte.dto.Issue;
import com.deloitte.entity.Project;
import com.deloitte.exception.ProjectNotFoundException;
import com.deloitte.repository.ProjectRepository;

@Service
public class ProjectServiceImpl implements ProjectService {

	@Autowired
	ProjectRepository projectRepository;

	@Autowired
	IssueFeign issueFeign;

	@Override
	public Project createProject(Project project) {

		return projectRepository.save(project);
	}

	@Override
	public List<Project> getAllProjects() {
		// TODO Auto-generated method stub
		return projectRepository.findAll();
	}

	@Override
	public Project getProjectById(long projectId) {
		Project project = projectRepository.findById(projectId).orElse(null);

		if (project == null) {
			throw new ProjectNotFoundException("Project not found with id: " + projectId);
		}
		
		return project;
	}

	@Override
	public Project updateProject(Project project) {

		return projectRepository.save(project);
	}

	@Override
	public boolean deleteProject(long projectId) {
		Project project = projectRepository.findById(projectId).orElse(null);

		if (project == null) {
			throw new ProjectNotFoundException("Project not found with id: " + projectId);
		}

		projectRepository.deleteById(projectId);
		return true;

	}

	@Override
	public List<Project> getProjectByOwnerId(long ownerId) {

		return projectRepository.findByProjectOwner(ownerId);
	}

	// Inter - Service Communication (Project Service -> Issue Service)

	@Override
	public List<Issue> getIssuesByProjectId(long projectId) {
		Project project = projectRepository.findById(projectId).orElse(null);
		if (project == null) {
			throw new ProjectNotFoundException("Project not found with id: " + projectId);
		}
		ResponseEntity<List<Issue>> responseEntity = issueFeign.getIssuesByProjectId(projectId);
		if (responseEntity.getStatusCode().is2xxSuccessful()) {
			return responseEntity.getBody();
		}
		return null;

	}

}
