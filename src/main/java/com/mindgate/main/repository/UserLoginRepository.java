package com.mindgate.main.repository;

import java.util.List;

import com.mindgate.main.domain.UserLogin;
import com.mindgate.main.dto.LoginResponseDto;

public interface UserLoginRepository {

	LoginResponseDto userLogin(String username , String password);
	public List<UserLogin> getAllUsers();
	
}
