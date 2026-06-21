package com.mindgate.main.repository.rowmapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.mindgate.main.domain.UserLogin;

public class UserLoginRowMapper implements RowMapper<UserLogin>{

	@Override
    public UserLogin mapRow(ResultSet rs, int rowNum) throws SQLException {
        UserLogin userLogin = new UserLogin();
        userLogin.setUserName(rs.getString("username"));
        userLogin.setPassword(rs.getString("password"));
        userLogin.setEmployeeId(rs.getString("employee_id"));
        
        return userLogin;        
    }

}
