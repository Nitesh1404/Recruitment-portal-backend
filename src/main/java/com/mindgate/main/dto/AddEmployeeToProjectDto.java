package com.mindgate.main.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AddEmployeeToProjectDto {
	private String employeeId;
	private String jobId;
}
