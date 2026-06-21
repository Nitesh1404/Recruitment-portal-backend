package com.mindgate.main.repository.dtomapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.mindgate.main.domain.Project;
import com.mindgate.main.dto.EmployeeDto;
import com.mindgate.main.dto.ProjectDto;

public class EmployeeDtoMapper implements RowMapper<EmployeeDto>{

	@Override
	public EmployeeDto mapRow(ResultSet rs, int rowNum) throws SQLException {
				
		String employeeId= rs.getString("employee_id");
		String employeeName= rs.getString("employee_name");
		String email= rs.getString("email");
		Long contactNumber = rs.getLong("contact_number");
		String skill1= rs.getString("skill_1");
		String skill2= rs.getString("skill_2");
		String skill3= rs.getString("skill_3");
		String skill4= rs.getString("skill_4");
		Long salary = rs.getLong("salary");
		String managerId= rs.getString("manager_id");
		String role= rs.getString("role");
		String projectId= rs.getString("project_id");
		String isAvailable = rs.getString("is_available");
		
		EmployeeDto employeeDetailsDto= new EmployeeDto(employeeId, employeeName, 
				email,contactNumber, skill1, skill2, skill3, skill4,salary,  managerId, role, projectId , isAvailable);
		
		return employeeDetailsDto;
	}
	
}
