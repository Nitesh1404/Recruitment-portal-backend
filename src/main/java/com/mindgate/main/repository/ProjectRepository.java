package com.mindgate.main.repository;

import java.util.List;

import com.mindgate.main.domain.Job;
import com.mindgate.main.domain.Project;
import com.mindgate.main.dto.ProjectDto;
import com.mindgate.main.dto.ProjectUpdateDto;

public interface ProjectRepository {
	List<ProjectDto> getAllProjects();
	boolean updateRemainingBudget(ProjectUpdateDto projectUpdateDto);
	ProjectDto getProjectById(String id);
	ProjectDto getAllProjectsForPm(String pmId);
	boolean updateRemainingBudget(double budget, String projectId);
	double getBudget(String projectId);
	String getProjectIdByJobId(String jobId);
	double getRemainingBudget(String projectId);
	ProjectDto getAllProjectForTl(String teamLeadId);
}
