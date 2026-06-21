package com.mindgate.main.dto;

import com.mindgate.main.domain.Project;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EmployeeDto {
	
	private String employeeId;
	private String employeeName;
	private String email;
	private Long contactNumber;
	private String skill1;
	private String skill2;
	private String skill3;
	private String skill4;
	private Long salary;
	private String managerId;
	private String role;
	private String projectId;
	private String isAvailable;
	
	//Constructor
	public EmployeeDto() {
		
	}
}
