package com.mindgate.main.repository.dtomapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.mindgate.main.dto.LoginResponseDto;

public class LoginResponseDtoMapper implements RowMapper<LoginResponseDto> {

	@Override
	public LoginResponseDto mapRow(ResultSet rs, int rowNum) throws SQLException {
		String employeeId = rs.getString("employee_id");
		String role = rs.getString("role");
		String employeeName = rs.getString("employee_name");
		String email = rs.getNString("email");
		String contactNumber = rs.getString("contact_number");
		String managerId = rs.getString("manager_id");
		String projectId = rs.getString("project_id");
		String userName = rs.getString("username");
		String password = rs.getString("password");
		return new LoginResponseDto(employeeId, role, employeeName, email, contactNumber, managerId, projectId,
				userName, password);
	}
}
