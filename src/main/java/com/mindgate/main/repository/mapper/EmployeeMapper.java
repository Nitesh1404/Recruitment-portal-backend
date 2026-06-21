package com.mindgate.main.repository.mapper;

import com.mindgate.main.domain.Employee;
import com.mindgate.main.dto.EmployeeDto;

public class EmployeeMapper {

	public EmployeeMapper() {
		// TODO Auto-generated constructor stub
	}
	
	public static Employee mapToEmployeeDto(EmployeeDto employeeDto , Employee employee) {
		employee.setEmployeeId(employeeDto.getEmployeeId());
		employee.setEmployeeName(employeeDto.getEmployeeName());
		employee.setEmail(employeeDto.getEmail());
		employee.setContactNumber(employeeDto.getContactNumber());
		employee.setSalary(employeeDto.getSalary());
		employee.setSkill1(employeeDto.getSkill1());
		employee.setSkill2(employeeDto.getSkill2());
		employee.setSkill3(employeeDto.getSkill3());
		employee.setSkill4(employeeDto.getSkill4());
		employee.setManagerId(employeeDto.getManagerId());
		employee.setRole(employeeDto.getRole());
		employee.setProjectId(employeeDto.getProjectId());
		
		return employee;
	}
}
