package com.mindgate.main.service;

import java.util.List;

import com.mindgate.main.dto.AddEmployeeToProjectDto;
import com.mindgate.main.dto.EmployeeDto;
import com.mindgate.main.dto.JobDto;
import com.mindgate.main.dto.JobForPmDto;
import com.mindgate.main.dto.ProjectDto;

public interface ProjectManagerService {
	ProjectDto getAllProjectsForPm(String pmId);
	List<EmployeeDto> getWorkbenchEmployeesBySkills(String jobId);
	boolean addEmployeeToProject(AddEmployeeToProjectDto addEmployeeToProjectDto);
	boolean forwardToHr(String jobId);
	List<JobForPmDto> getTerminatedJobs(String pmId);
	List<JobForPmDto> getForwardedJobs(String pmId);
	JobDto getJobForPmByJobId(String jobId);
	List<JobForPmDto> getPendingJobs(String pmId);
	

}
