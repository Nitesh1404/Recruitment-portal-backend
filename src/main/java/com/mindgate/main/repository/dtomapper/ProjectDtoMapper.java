package com.mindgate.main.repository.dtomapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.mindgate.main.dto.ProjectDto;

public class ProjectDtoMapper implements RowMapper<ProjectDto>{

	@Override
	public ProjectDto mapRow(ResultSet rs, int rowNum) throws SQLException {

		 String projectId = rs.getString("project_id");
	     String projectName = rs.getString("project_name");
	     double projectBudget = rs.getDouble("project_budget");
	     double remainingBudget= rs.getDouble("remaining_budget");
	     String projectManagerId= rs.getString("project_manager_id");
	     
	     ProjectDto projectDto= new ProjectDto(projectId, projectName, projectBudget, remainingBudget, 
	    		 projectManagerId);
		
		
		return projectDto;
	}

}
