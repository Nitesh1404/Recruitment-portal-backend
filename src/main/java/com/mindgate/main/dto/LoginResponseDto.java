package com.mindgate.main.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginResponseDto {
	
	private String employeeId;
    private String role;
    private String employeeName;
    private String email;
    private String phoneNumber;
    private String reportingManager;
    private String projectId;
    private String userName;
    private String password;
	
	//Constructor
    public LoginResponseDto() {

    }
}
