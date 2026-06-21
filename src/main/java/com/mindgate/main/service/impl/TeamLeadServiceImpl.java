package com.mindgate.main.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.mindgate.main.constant.ResponseConstants;
import com.mindgate.main.domain.Job;
import com.mindgate.main.dto.JobDto;
import com.mindgate.main.dto.OutputResponseDto;
import com.mindgate.main.dto.ProjectDto;
import com.mindgate.main.repository.EmployeeRepository;
import com.mindgate.main.repository.JobRepository;
import com.mindgate.main.repository.ProjectRepository;
import com.mindgate.main.service.TeamLeadService;

@Service
public class TeamLeadServiceImpl implements TeamLeadService{

	JobRepository jobRepository;
	EmployeeRepository employeeRepository;
	ProjectRepository projectRepository;
	
	
    
 public TeamLeadServiceImpl(JobRepository jobRepository, EmployeeRepository employeeRepository,
			ProjectRepository projectRepository) {
		super();
		this.jobRepository = jobRepository;
		this.employeeRepository = employeeRepository;
		this.projectRepository = projectRepository;
	}
 
 	OutputResponseDto outputResponseDto= new OutputResponseDto();

@Override
 public List<JobDto> getAllJob(String teamLeadId) {
 
     List<JobDto> jobDtoList = jobRepository.getAllJob(teamLeadId);
     
     if(jobDtoList != null) {
         outputResponseDto.setStatusCode(ResponseConstants.STATUS_200);
         outputResponseDto.setMessage(ResponseConstants.STATUS_200_MESSAGE);
         outputResponseDto.setData(jobDtoList);
     }else {
    	 outputResponseDto.setStatusCode(ResponseConstants.STATUS_401);
    	 outputResponseDto.setMessage(ResponseConstants.STATUS_401_MESSAGE);
    	 outputResponseDto.setData(null);
     }
     return jobDtoList;
 }
 
 @Override
 public String addJob(Job job) {
	 System.out.println("TO check project id:    "+job);
        return  jobRepository.addJob(job);
     
 }
 @Override
 public String updateJob(JobDto jobDto) {
         
     return jobRepository.updateJob(jobDto);
 }

 @Override
 public Job getJobByJobId(String jobId) {
     return jobRepository.getJobByJobIdForTl(jobId);
 }

@Override
public ProjectDto getAllProjectForTl(String teamLeadId) {
	return projectRepository.getAllProjectForTl(teamLeadId);
}
	
}
