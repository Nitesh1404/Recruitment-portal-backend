package com.mindgate.main.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mindgate.main.domain.UserLogin;
import com.mindgate.main.dto.OutputResponseDto;
import com.mindgate.main.dto.ResponseDto;
import com.mindgate.main.service.UserLoginService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("userlogin")
@CrossOrigin("http://localhost:4200")
public class UserLoginController {
	
	//Constructor
	UserLoginService userLoginService;
	
    public UserLoginController(UserLoginService userLoginService) {
        this.userLoginService = userLoginService;
    }
    
    
    @PostMapping("login")
    public ResponseEntity<OutputResponseDto> fetchSingleEmployee(@RequestBody UserLogin userLogin){
    	String username = userLogin.getUserName();
    	String password = userLogin.getPassword();
    	OutputResponseDto loginOutputResponseDto = userLoginService.userLogin(username, password);
    	if(loginOutputResponseDto.getStatusCode().equals("200")) {
    		return ResponseEntity.status(HttpStatus.OK).body(loginOutputResponseDto);
    	}
    	return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(loginOutputResponseDto);
    }

    
    //Select All
    @GetMapping("users")
    public ResponseEntity<List<UserLogin>> fetchAllUsers(){
    	return ResponseEntity.status(HttpStatus.OK).body(userLoginService.getAllUsers());
    }
}
