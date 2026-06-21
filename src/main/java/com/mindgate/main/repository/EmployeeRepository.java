package com.mindgate.main.repository;

import java.util.List;

import com.mindgate.main.domain.Employee;
import com.mindgate.main.dto.EmployeeDto;
import com.mindgate.main.dto.EmployeeUpdateDto;


public interface EmployeeRepository {
	
//	public List<EmployeeDto> getWorkbenchEmployeesBySkill(String skill1, String skill2, String skill3, String skill4);
	public boolean updateEmployeeProject(EmployeeUpdateDto employeeUpdateDto);
	public String addEmployeeDetails(Employee employee);
	public String getNextEmployeeId();
	public EmployeeDto getEmployeeById(String empId);
	public List<EmployeeDto> getAllWorkbenchEmployees();
	List<EmployeeDto> getWorkbenchEmployeesBySkill(String jobId);
	double getEmployeeSalary(String empId);
	boolean updateInterviewerAvailability(String empId, boolean flag);
	String getManagerIdByprojectId(String projectId);
	public List<EmployeeDto> getInterviewer();
	
}
