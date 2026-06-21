package com.mindgate.main.repository.impl;

import java.util.List;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.mindgate.main.domain.Employee;
import com.mindgate.main.dto.EmployeeDto;
import com.mindgate.main.dto.EmployeeUpdateDto;
import com.mindgate.main.dto.ProjectDto;
import com.mindgate.main.repository.EmployeeRepository;
import com.mindgate.main.repository.dtomapper.EmployeeDtoMapper;
import com.mindgate.main.repository.dtomapper.ProjectDtoMapper;
import com.mindgate.main.repository.rowmapper.EmployeeRowMapper;

@Repository
public class EmployeeRepositoryImpl implements EmployeeRepository{
	
	private JdbcTemplate jdbcTemplate;

	//Constructor Injection
	public EmployeeRepositoryImpl(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	private static final String GET_WORKBENCH_EMPLOYEES_BY_SKILL = "SELECT e.* FROM company_employee_details e , job_description j WHERE j.job_id=? AND e.project_id IS NULL AND (e.skill_1 IN(j.skill_1, j.skill_2, j.skill_3, j.skill_4) OR e.skill_2 IN(j.skill_1, j.skill_2, j.skill_3, j.skill_4) OR e.skill_3 IN(j.skill_1, j.skill_2, j.skill_3, j.skill_4) OR e.skill_4 IN(j.skill_1, j.skill_2, j.skill_3, j.skill_4))";
	private static final String GET_ALL_WORKBENCH_EMPLOYEES = "SELECT * FROM company_employee_details WHERE project_id IS NULL";
	private static final String GET_EMPLOYEE_BY_ID="SELECT * FROM company_employee_details WHERE employee_id= ?";
	private static final String UPDATE_EMPLOYEE_PROJECT="UPDATE company_employee_details SET manager_id=?, project_id= ? WHERE employee_id=?";
	private static final String GENERATE_EMPLOYEE_ID = "SELECT company_employee_id_seq.NEXTVAL FROM dual";
	private static final String INSERT_EMPLOYEE_DETAILS="INSERT INTO company_employee_details VALUES(?,?,?,?,?,?,?,?,?,?,?,?,'NO')";
	private static final String GET_EMPLOYEE_SALARY= "SELECT salary FROM company_employee_details WHERE employee_id=?";
	private static final String UPDATE_INTERVIEW_AVAILABILITY= "UPDATE company_employee_details SET is_available= ? WHERE employee_id=?";
	private static final String GET_MANAGER_BY_PROJECT_ID = "SELECT * FROM project_details Where project_id = ?";
	
	private static final String GET_INTERVIEWER = "SELECT * FROM company_employee_details WHERE UPPER(role) = 'INTERVIEWER'" ;

	
	@Override
	public String getNextEmployeeId() {
		Integer nextVal= jdbcTemplate.queryForObject(GENERATE_EMPLOYEE_ID, Integer.class);
		return "EM"+nextVal;
	}
	
	@Override
	public String addEmployeeDetails(Employee employee) {
		employee.setEmployeeId(getNextEmployeeId());
		Object[] parameters= {employee.getEmployeeId(), employee.getEmployeeName(), employee.getEmail(), employee.getContactNumber(), employee.getSkill1(), 
				employee.getSkill2(), employee.getSkill3(), employee.getSkill4(), employee.getSalary(), employee.getManagerId(), 
				employee.getRole(), employee.getProjectId()};
		int count= jdbcTemplate.update(INSERT_EMPLOYEE_DETAILS, parameters);
		if(count>0) {
			return employee.getEmployeeId();
		}
		return null;
	}
	
	@Override
	public List<EmployeeDto> getWorkbenchEmployeesBySkill(String jobId) {
		return jdbcTemplate.query(GET_WORKBENCH_EMPLOYEES_BY_SKILL, new EmployeeDtoMapper(), jobId);
	}
	
	@Override
	public boolean updateEmployeeProject(EmployeeUpdateDto employeeUpdateDto) {
		Object[] parameters= {employeeUpdateDto.getManagerId() ,employeeUpdateDto.getProjectId(), employeeUpdateDto.getEmployeeId()};
		int count= jdbcTemplate.update(UPDATE_EMPLOYEE_PROJECT, parameters);
		if(count>0) {
			return true;
			}
		return false;
	}
	@Override
	public EmployeeDto getEmployeeById(String empId) {
		try {
			EmployeeDto employeeDetailsDto= jdbcTemplate.queryForObject(GET_EMPLOYEE_BY_ID, new EmployeeDtoMapper(), empId);
			return employeeDetailsDto;
		}catch(Exception e) {
			return null;
		}
	}
	
	@Override
	public List<EmployeeDto> getAllWorkbenchEmployees(){
		return jdbcTemplate.query(GET_ALL_WORKBENCH_EMPLOYEES, new EmployeeDtoMapper());
	}
	
	@Override
	public double getEmployeeSalary(String empId) {
		return jdbcTemplate.queryForObject(GET_EMPLOYEE_SALARY, double.class, empId);
	}
	
	@Override
	public boolean updateInterviewerAvailability(String empId, boolean flag) {
		int count= jdbcTemplate.update(UPDATE_INTERVIEW_AVAILABILITY, flag?"YES":"NO" ,empId);
		if(count>0) {
			return true;
		}
		return false;
	}
	
	@Override
	public String getManagerIdByprojectId(String projectId) {
		ProjectDto projectDto = jdbcTemplate.queryForObject(GET_MANAGER_BY_PROJECT_ID, new ProjectDtoMapper() , projectId);
		
		return projectDto.getProjectManagerid();
	}
	
	@Override
	public List<EmployeeDto> getInterviewer(){
		return jdbcTemplate.query(GET_INTERVIEWER, new EmployeeDtoMapper());
	}
	
}
