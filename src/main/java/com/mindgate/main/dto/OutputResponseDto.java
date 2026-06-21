package com.mindgate.main.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OutputResponseDto {
	//NAMED AS 'ResponseDto' in Priti's Code
	
    private String statusCode;
    private String message;
    private Object data;
    
    //Constructor
    public OutputResponseDto() {

    }
}
