package com.mindgate.main.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mindgate.main.dto.JobDto;
import com.mindgate.main.repository.JobRepository;
import com.mindgate.main.service.JobService;

@Service
public class JobServiceImpl  implements JobService{

	private JobRepository jobRepository;

    public JobServiceImpl(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    @Override
    public List<JobDto> getAllJobsRequest() {
        // TODO Auto-generated method stub
        return jobRepository.getAllJobsForHr();
    }

    @Override
    public boolean postJobs(String jobId) {
        return  jobRepository.postJobDescription(jobId);
    }

    @Override
    public List<JobDto> getAllPostedJobs() {
        
        return jobRepository.getAllPostedJobs();
    }
	
}
