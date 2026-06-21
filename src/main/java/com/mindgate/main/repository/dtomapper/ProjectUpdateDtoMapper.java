package com.mindgate.main.repository.dtomapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.mindgate.main.dto.ProjectUpdateDto;

public class ProjectUpdateDtoMapper implements RowMapper<ProjectUpdateDto>{

	@Override
	public ProjectUpdateDto mapRow(ResultSet rs, int rowNum) throws SQLException {
		String projectId= rs.getString("project_id");
		double remainingBudget= rs.getDouble("remaining_budget");
		
		ProjectUpdateDto projectUpdateDto= new ProjectUpdateDto(projectId, remainingBudget);
		return projectUpdateDto;
	}

	
	
}
