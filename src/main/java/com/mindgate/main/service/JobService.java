package com.mindgate.main.service;

import java.util.List;

import com.mindgate.main.dto.JobDto;

public interface JobService {

	public List<JobDto> getAllJobsRequest();
    public boolean postJobs(String jobId);
    public List<JobDto> getAllPostedJobs();
	
}
