package com.mindgate.main.repository.dtomapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.mindgate.main.dto.EmployeeUpdateDto;

public class EmployeeUpdateDtoMapper implements RowMapper<EmployeeUpdateDto>{

	@Override
	public EmployeeUpdateDto mapRow(ResultSet rs, int rowNum) throws SQLException {
		
		String employeeId= rs.getString("employee_id");
		String managerId= rs.getString("manager_id");
		String projectid= rs.getString("project_id");
		
		EmployeeUpdateDto employeeUpdateDto= new EmployeeUpdateDto(employeeId, managerId, projectid);
		
		return employeeUpdateDto;
	}

}
