package com.mindgate.main.service;

import java.util.List;

import com.mindgate.main.domain.UserLogin;
import com.mindgate.main.dto.OutputResponseDto;

public interface UserLoginService {

	OutputResponseDto userLogin(String username , String password);
    public List<UserLogin> getAllUsers();
	
}
