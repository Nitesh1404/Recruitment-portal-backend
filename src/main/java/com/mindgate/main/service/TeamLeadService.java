package com.mindgate.main.service;

import java.util.List;

import com.mindgate.main.domain.Job;
import com.mindgate.main.dto.JobDto;
import com.mindgate.main.dto.ProjectDto;

public interface TeamLeadService {

	public List<JobDto> getAllJob(String teamLeadId);
    public String updateJob(JobDto jobDto);
    public String addJob(Job job);    
    public Job getJobByJobId (String jobId);
    ProjectDto getAllProjectForTl(String teamLeadId);
	
}
