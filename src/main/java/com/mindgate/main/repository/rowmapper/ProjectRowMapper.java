package com.mindgate.main.repository.rowmapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.mindgate.main.domain.Project;

public class ProjectRowMapper implements RowMapper<Project> {

	@Override
	public Project mapRow(ResultSet rs, int rowNum) throws SQLException {
		         String projectId = rs.getString("project_id");
			     String projectName = rs.getString("project_name");
			     double projectBudget = rs.getDouble("project_budget");
			     double remainingBudget= rs.getDouble("remaining_budget");
			     String projectManagerId= rs.getString("project_manager_id");
			     
			     Project projectDetailsDomain= new Project(projectId, projectName, projectName, projectBudget, 
			    		 remainingBudget, projectManagerId);
			     
		         return projectDetailsDomain;
	}
	
	
	
}
