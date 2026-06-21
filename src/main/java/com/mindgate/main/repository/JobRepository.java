package com.mindgate.main.repository;

import java.util.List;

import com.mindgate.main.domain.Job;
import com.mindgate.main.dto.JobDto;
import com.mindgate.main.dto.JobForPmDto;

public interface JobRepository {

	JobDto getJobById(String jobId);
	boolean postJobDescription(String jobId);
	List<JobDto> getAllJobsForHr();
	List<JobDto> getAllPostedJobs();
	String updateJob(JobDto jobDto);
	List<JobForPmDto> getJobsForPm(String pmId);
	boolean updateOpenings(String jobId, int opening);
	boolean updateJdStatus(String jobId, String status);
	String getPmbyJobId(String jobId);
	int getJobOpenings(String jobId);
	List<JobDto> getAllJob(String teamLeadId);
	String addJob(Job jobDescription);
	Job getJobByJobIdForTl(String jobId);
	List<JobForPmDto> getTerminatedForPm(String pmId);
	List<JobForPmDto> getForwardedForPm(String pmId);

}
