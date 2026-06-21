package com.mindgate.main.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.mindgate.main.constant.ResponseConstants;
import com.mindgate.main.domain.UserLogin;
import com.mindgate.main.dto.OutputResponseDto;
import com.mindgate.main.dto.LoginResponseDto;
import com.mindgate.main.repository.UserLoginRepository;
import com.mindgate.main.service.UserLoginService;

@Service
public class UserLoginServiceImpl implements UserLoginService{

	private UserLoginRepository userLoginRepository;
	
    public UserLoginServiceImpl(UserLoginRepository userLoginRepository) {
        this.userLoginRepository = userLoginRepository;
    }
    @Override
    public OutputResponseDto userLogin(String username, String password) {
        LoginResponseDto loginResponseDto = userLoginRepository.userLogin(username, password);
        OutputResponseDto loginOutputResponseDto = new OutputResponseDto() ;
        if(loginResponseDto != null && loginResponseDto.getUserName().equals(username) && loginResponseDto.getPassword().equals(password)) {
            loginOutputResponseDto.setStatusCode(ResponseConstants.STATUS_200);
            loginOutputResponseDto.setMessage(ResponseConstants.STATUS_200_MESSAGE);
            loginOutputResponseDto.setData(loginResponseDto);
            
        }else {
            loginOutputResponseDto.setMessage(ResponseConstants.STATUS_401_MESSAGE);
            loginOutputResponseDto.setStatusCode(ResponseConstants.STATUS_401);
            loginOutputResponseDto.setData(null);
            return loginOutputResponseDto;
        }
        return loginOutputResponseDto;
    }
    @Override
    public List<UserLogin> getAllUsers() {

        List<UserLogin> userLoginList = new ArrayList<UserLogin>();
        for(UserLogin userLogin: userLoginRepository.getAllUsers()) {
            userLoginList.add(userLogin);
        }
        return userLoginList;
    }
	
	
}
