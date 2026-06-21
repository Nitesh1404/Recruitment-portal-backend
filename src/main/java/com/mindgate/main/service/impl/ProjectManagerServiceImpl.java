package com.mindgate.main.service.impl;

import java.util.List;

import javax.tools.SimpleJavaFileObject;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mindgate.main.dto.AddEmployeeToProjectDto;
import com.mindgate.main.dto.EmployeeDto;
import com.mindgate.main.dto.EmployeeUpdateDto;
import com.mindgate.main.dto.JobDto;
import com.mindgate.main.dto.JobForPmDto;
import com.mindgate.main.dto.ProjectDto;
import com.mindgate.main.dto.ProjectUpdateDto;
import com.mindgate.main.repository.EmployeeRepository;
import com.mindgate.main.repository.JobRepository;
import com.mindgate.main.repository.ProjectRepository;
import com.mindgate.main.service.ProjectManagerService;

@Service
public class ProjectManagerServiceImpl implements ProjectManagerService{

	EmployeeRepository employeeRepository;
	JobRepository jobRepository;
	ProjectRepository projectRepository;
	
	//Constructor Injection
	public ProjectManagerServiceImpl(EmployeeRepository employeeRepository, JobRepository jobRepository,
			ProjectRepository projectRepository) {
		this.employeeRepository = employeeRepository;
		this.jobRepository = jobRepository;
		this.projectRepository = projectRepository;
	} 
	
	@Override
	public List<JobForPmDto> getPendingJobs(String pmId) {
		return jobRepository.getJobsForPm(pmId);
	}
	@Override
	public List<JobForPmDto> getTerminatedJobs(String pmId) {
		
		return jobRepository.getTerminatedForPm(pmId);
	}
	
	@Override
	public List<JobForPmDto> getForwardedJobs(String pmId) {
		
		return jobRepository.getForwardedForPm(pmId);
	}
	
	
	@Override
	public ProjectDto getAllProjectsForPm(String pmId) {
		return projectRepository.getAllProjectsForPm(pmId);
	}
	
	@Override
	public List<EmployeeDto> getWorkbenchEmployeesBySkills(String jobId){
		return employeeRepository.getWorkbenchEmployeesBySkill(jobId);
	}
	
	@Override
    @Transactional
    public boolean addEmployeeToProject(AddEmployeeToProjectDto addEmployeeToProjectDto) {
        String jobId= addEmployeeToProjectDto.getJobId();
        String managerId= jobRepository.getPmbyJobId(jobId);
        String projectId= projectRepository.getProjectIdByJobId(jobId);
        
        int openings= jobRepository.getJobOpenings(jobId);
        
        if(openings >0) {
            EmployeeUpdateDto employeeUpdateDto= new EmployeeUpdateDto();
            employeeUpdateDto.setEmployeeId(addEmployeeToProjectDto.getEmployeeId());
            employeeUpdateDto.setManagerId(managerId);
            employeeUpdateDto.setProjectId(projectId);
            
            double salary=employeeRepository.getEmployeeSalary(addEmployeeToProjectDto.getEmployeeId());
            double budget= projectRepository.getRemainingBudget(projectId);
            double remainingBudget= budget-salary;
            
            if(remainingBudget>=0) {
                ProjectUpdateDto projectUpdateDto= new ProjectUpdateDto(projectId, remainingBudget);
                projectRepository.updateRemainingBudget(projectUpdateDto);
                                
                if(employeeRepository.updateEmployeeProject(employeeUpdateDto)) {
                    openings-=1;
                    jobRepository.updateOpenings(jobId, openings);
                    
                    if(openings<=0) {
                        jobRepository.updateJdStatus(jobId, "TERMINATED");
                    }
                    return true;
                }
            }
        }
        return false;
    }
	
	@Override
	public boolean forwardToHr(String jobId) {
		return jobRepository.updateJdStatus(jobId, "FORWARDED_TO_HR");
	}
	
	
	@Override
    public JobDto getJobForPmByJobId(String jobId) {
        return jobRepository.getJobById(jobId);
    }
	
}
