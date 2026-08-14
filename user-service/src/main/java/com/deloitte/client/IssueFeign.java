package com.deloitte.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.deloitte.dto.Issue;



@FeignClient(name = "issue-service", path = "/api/issues")
public interface IssueFeign {
	
	@GetMapping("/assignee/{assigneeId}")
	public ResponseEntity<List<Issue>> getIssuesByAssigneeId(@PathVariable long assigneeId);
}
