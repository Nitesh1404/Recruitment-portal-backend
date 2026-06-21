package com.mindgate.main.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserLoginDto {

	private String message;
    private String role;
    private String employeeId;
	
}
