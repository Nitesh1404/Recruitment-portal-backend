package com.mindgate.main.dto;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class JobDto {
	
	@NotBlank(message="Job Id can not be blank")
    private String jobId;
    @NotBlank(message="Job Title can not be blank")
    private String jobTitle;
    @NotBlank(message="Skiil1 can not be blank")
    private String skill1;
    @NotBlank(message="Skill2 can not be blank")
    private String skill2;
    private String skill3;
    private String skill4;
    @NotNull(message="Experience can not be blank")
    private int experience;
    private String isPosted;
    
    private LocalDate createdDate;
    @NotNull(message="Openings can not be blank")
    private int openings;
    private String jobDescription;
    private String jdStatus;
	
	
	//Constructor
	public JobDto(){
        
    }
}
