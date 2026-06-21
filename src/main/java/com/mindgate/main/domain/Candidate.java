package com.mindgate.main.domain;

import java.time.LocalDate;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Candidate {
	private String candidateId;
	private String jobId;

	@NotNull(message = "Candidate Name cannot be null")
	@NotBlank(message ="Candidate Name cannot be blank")
	private String candidateName;

	@NotNull(message = "Candidate email cannot be null")
	@NotBlank(message ="Candidate email cannot be blank")
	@Email(message = "Email is invalid")
	private String email;

	@Digits(integer=10 , fraction=0,message="Phone number must be a 10-digit number")
	private long phoneNumber;

	@NotNull(message = "To enter skill1 is mandatory")
	@NotBlank(message = "To enter skill1 is mandatory")
	private String skill1;
	
	@NotNull(message = "To enter skill2 is mandatory")
	@NotBlank(message = "To enter skill2 is mandatory")
	private String skill2;
	private String skill3;
	private String skill4;

	@NotNull(message = "Graduation stream cannot be null")
	@NotBlank(message ="Graduatinon stream cannot be blank")
	private String graduationStream;
	
	private String postGraduationStream;

	@NotNull(message = "Graduation passing year cannot be blank")
	private int graduationPassingYear;
	
	private int postGraduationPassingYear;
	private int experience;

	@NotNull(message = "SSC percentage cannot be null")
	private double sscPercentage;

	@NotNull(message = "HSC percentage cannot be null")
	private double hscPercentage;

	@NotNull(message = "Graduation CGPA cannot be blank")
	private double graduationCGPA;
	
	private double postGraduationCGPA;
	private String isShortlisted;
	private double salaryOffered;
	private String selectionMailSent;
	private String invitationMailSent;

	// Constructor
	public Candidate() {

	}

}
