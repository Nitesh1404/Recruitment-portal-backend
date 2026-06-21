package com.mindgate.main.dto;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InterviewerDto {
	private String interviewId;
    private String candidateId;
    private String jobId;
    private String interviewerId;
    private String interviewStatus;
    
//    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern="dd-MM-yyyy")
    private LocalDate interviewDate;
}
