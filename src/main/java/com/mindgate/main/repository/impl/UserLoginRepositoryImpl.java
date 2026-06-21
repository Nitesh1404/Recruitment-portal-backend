package com.mindgate.main.repository.impl;

import java.sql.Connection;
import java.util.List;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.mindgate.main.domain.UserLogin;
import com.mindgate.main.dto.LoginResponseDto;
import com.mindgate.main.repository.UserLoginRepository;
import com.mindgate.main.repository.dtomapper.LoginResponseDtoMapper;
import com.mindgate.main.repository.rowmapper.UserLoginRowMapper;

@Repository
public class UserLoginRepositoryImpl implements UserLoginRepository{

	//Constructor Injection
	private JdbcTemplate jdbcTemplate;
    public UserLoginRepositoryImpl(JdbcTemplate jdbcTemplate) {
           this.jdbcTemplate = jdbcTemplate;
           System.out.println("LoginRepository object created !");
    }
    
    Connection connection = null;
    
    //Prepared Statements/ Queries
    private static final String getUserRole ="SELECT c.role, u.employee_id, u.username, u.password, c.employee_name, c.email, c.contact_number, c.manager_id, c.project_id FROM user_login_details u JOIN company_employee_details c ON u.employee_id = c.employee_id WHERE u.username = ? AND u.password = ?";
    private static final String getAllUsers = "SELECT * FROM user_login_details";

    @Override
    public LoginResponseDto userLogin(String username, String password) {
        try {
        List<LoginResponseDto> results = jdbcTemplate.query(getUserRole,new LoginResponseDtoMapper(),username,password);
        System.out.println("results====>"+results);
        return results.isEmpty() ? null: results.get(0);
        }catch(EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Override
    public List<UserLogin> getAllUsers() {
        return jdbcTemplate.query(getAllUsers, new UserLoginRowMapper());
    }
	
}

