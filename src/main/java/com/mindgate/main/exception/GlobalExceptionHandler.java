package com.mindgate.main.exception;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.mindgate.main.dto.ErrorResponseDto;

@ControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {
	
	@Override
	protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
			HttpHeaders headers, HttpStatusCode status, WebRequest request) {
		
		List<ObjectError> errorList = ex.getAllErrors();
		Map<String, String> validationErrors = new HashMap<String, String>();
		
		for (ObjectError objectError : errorList) {
			FieldError error = (FieldError) objectError;
			String field = error.getField();
			String message = error.getDefaultMessage();
			validationErrors.put(field , message);
		}
		
		System.out.println("Entered in exception");
		
		return new ResponseEntity<Object>(validationErrors , HttpStatus.BAD_REQUEST);
		
	}
	
}
