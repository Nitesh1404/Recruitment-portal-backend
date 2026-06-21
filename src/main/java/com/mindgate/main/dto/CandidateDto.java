package com.mindgate.main.dto;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CandidateDto {
	private String candidateId;
	private JobDto job;
	
	@NotNull(message = "Candidate name cannot be blank")
	private String candidateName;
	
	@NotNull(message = "Email cannot be blank")
	@Email(message = "Enter valid email")
    private String email;
	
	@NotNull(message = "Number cannot be blank")
    private long phoneNumber;
	
	@NotNull(message = "It is mandatory to write 1st skill")
    private String skill1;
	
	@NotNull(message = "It is mandatory to write 2nd skill")
    private String skill2;
    private String skill3;
    private String skill4;
    
    @NotNull(message="Graduation stream cannot be blank")
    private String graduationStream;
    private String postgradutationStream;
    
    @NotNull(message="Graduation passing year cannot be blank")
    private int graduationPassingYear;
    
    private int postGraduationPassingYear;
    
    private int experience;
    
    @NotNull(message="SSC percentage cannot be blank")
    private double sscPercentage;
    
    @NotNull(message="HSC percentage cannot be blank")
    private double hscPercentage;
    
    @NotNull(message="Graduation CGPA cannot be blank")
    private double graduationCGPA;
    
    private double postgraduationCGPA;
    private String isShortlisted;
    private String confirmationMailSent;
    private String invitationMailSent;

}
