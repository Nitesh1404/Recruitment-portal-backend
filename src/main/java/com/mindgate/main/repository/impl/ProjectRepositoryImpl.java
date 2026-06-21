package com.mindgate.main.repository.impl;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.mindgate.main.domain.Project;
import com.mindgate.main.dto.EmployeeDto;
import com.mindgate.main.dto.JobDto;
import com.mindgate.main.dto.JobForPmDto;
import com.mindgate.main.dto.ProjectDto;
import com.mindgate.main.dto.ProjectUpdateDto;
import com.mindgate.main.dto.hrJobDto;
import com.mindgate.main.repository.ProjectRepository;
import com.mindgate.main.repository.dtomapper.JobDtoMapper;
import com.mindgate.main.repository.dtomapper.JobForPmDtoMapper;
import com.mindgate.main.repository.dtomapper.ProjectDtoMapper;
import com.mindgate.main.repository.dtomapper.ProjectUpdateDtoMapper;
import com.mindgate.main.repository.dtomapper.hrJobDtoMapper;
import com.mindgate.main.repository.rowmapper.ProjectRowMapper;

@Repository
public class ProjectRepositoryImpl implements ProjectRepository{

	private JdbcTemplate jdbcTemplate;

	//Constructor Injection
	public ProjectRepositoryImpl(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	private static final String GET_ALL_PROJECTS= "SELECT * FROM project_details";
	private static final String UPDATE_REMAINING_BUDGET= "UPDATE project_details SET remaining_budget=? WHERE project_id=?";
	private static final String GET_PROJECT_BY_ID="SELECT * FROM project_details WHERE project_id=?";
	private static final String GET_ALL_PROJECT_FOR_PM= "SELECT * FROM project_details WHERE project_manager_id = ?";
	private static final String GET_PROJECT_BY_JOB_ID = "SELECT * FROM job_description WHERE job_id = ?";
	private static final String GET_PROJECT_BUDGET= "SELECT remaining_budget FROM project_details WHERE project_id=?";
	private static final String GET_PROJECT_FOR_TL = "select p.project_name ,p.project_id,p.project_budget,p.remaining_budget,p.project_manager_id from project_details p join company_employee_details c on c.manager_id = p.project_manager_id where employee_id = ? ";
	
	
	@Override
	public List<ProjectDto> getAllProjects(){
		return jdbcTemplate.query(GET_ALL_PROJECTS, new ProjectDtoMapper());
	}
	
	@Override
	public ProjectDto getProjectById(String id) {
		return jdbcTemplate.queryForObject(GET_PROJECT_BY_ID, new ProjectDtoMapper(), id);
	}
	
	@Override
	public boolean updateRemainingBudget(ProjectUpdateDto projectUpdateDto) {
		Object[] parameters= {projectUpdateDto.getRemainingBudget(), projectUpdateDto.getProjectId()};
		int count= jdbcTemplate.update(UPDATE_REMAINING_BUDGET, parameters);
		if(count>0) {
			return true;
		}
		return false;
	}
	
	@Override
	public ProjectDto getAllProjectsForPm(String pmId){
		return jdbcTemplate.queryForObject(GET_ALL_PROJECT_FOR_PM, new ProjectDtoMapper(), pmId);
	}
	
	@Override
	public boolean updateRemainingBudget(double budget, String projectId) {
		Object[] parameters= {budget, projectId};
		int count= jdbcTemplate.update(UPDATE_REMAINING_BUDGET, parameters);
		if(count>0) {
			return true;
		}
		return false;
	}
	
	@Override
	public double getBudget(String projectId) {
		return jdbcTemplate.queryForObject(GET_PROJECT_BUDGET, double.class, projectId);
	}
	
	@Override
	public String getProjectIdByJobId(String jobId) {
		hrJobDto hrJobDto = jdbcTemplate.queryForObject(GET_PROJECT_BY_JOB_ID, new hrJobDtoMapper() ,jobId);
		
		return hrJobDto.getProjectId();
	}
	
	@Override
    public double getRemainingBudget(String projectId) {
        return jdbcTemplate.queryForObject(GET_PROJECT_BUDGET, double.class, projectId);
    }

	@Override
    public ProjectDto getAllProjectForTl(String teamLeadId) {
        
        return jdbcTemplate.queryForObject(GET_PROJECT_FOR_TL,new ProjectDtoMapper(),teamLeadId);
    }

}
