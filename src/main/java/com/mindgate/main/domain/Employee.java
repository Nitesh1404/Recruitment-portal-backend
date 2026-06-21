package com.mindgate.main.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class Employee {
	private String employeeId;
	private String employeeName;
    private String email;
    private long contactNumber;
    private String skill1;
    private String skill2;
    private String skill3;
    private String skill4;
    private double salary;
    private String managerId;
    private String role;
    private String projectId;
    private String isAvailable;
    
//    //Constructor
//	public Employee(String employeeName, String email, long contactNumber, String skill1,
//			String skill2, String skill3, String skill4, double salary, String managerId, String role,
//			String projectId) {
//		this.employeeName = employeeName;
//		this.email = email;
//		this.contactNumber = contactNumber;
//		this.skill1 = skill1;
//		this.skill2 = skill2;
//		this.skill3 = skill3;
//		this.skill4 = skill4;
//		this.salary = salary;
//		this.managerId = managerId;
//		this.role = role;
//		this.projectId = projectId;
//	}
        
        
}
