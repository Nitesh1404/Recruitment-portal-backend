package com.mindgate.main.controller;


import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mindgate.main.constant.AssessmentResponseConstant;
import com.mindgate.main.domain.Interview;
import com.mindgate.main.dto.AssessmentRequestDto;
import com.mindgate.main.dto.AssessmentResponseDto;
import com.mindgate.main.dto.InsertUpdateDto;
import com.mindgate.main.dto.InterviewResponseDto;
import com.mindgate.main.dto.InterviewUpdateDto;
import com.mindgate.main.repository.InterviewRepository;
import com.mindgate.main.service.InterviewerService;

@RestController
@RequestMapping("interviewer")
@CrossOrigin("http://localhost:4200")
public class InterviewerController {

	private InterviewerService interviewerService;
	private InterviewRepository interviewDetailsRepository;	
	
	public InterviewerController(InterviewerService interviewerService,
			InterviewRepository interviewDetailsRepository) {
		super();
		this.interviewerService = interviewerService;
		this.interviewDetailsRepository = interviewDetailsRepository;
	}



	@PostMapping("addassessment")
    public ResponseEntity<InsertUpdateDto> addAssessment(@RequestBody AssessmentRequestDto assessmentRequestDto) {
        if(interviewerService.addNewAssessment(assessmentRequestDto)!=null) {
        return ResponseEntity.status(HttpStatus.CREATED).body(new InsertUpdateDto(AssessmentResponseConstant.status_201, AssessmentResponseConstant.status_201_message));
        }
    return ResponseEntity.status(HttpStatus.CREATED).body(new InsertUpdateDto(AssessmentResponseConstant.status_400, AssessmentResponseConstant.status_400_message));
    }
	
	
	
	@GetMapping("getassessment/{interviewId}")
	public AssessmentResponseDto viewAssessmentbyInterviewId(@PathVariable String interviewId) {
		return interviewerService.getAssessmentByInterviewId(interviewId);
	}
	
	@GetMapping("scheduledinterviews/{interviewerId}")
    public ResponseEntity<List<InterviewResponseDto>> getAllScheduledInterviews(@PathVariable String interviewerId){
		
        return ResponseEntity.status(HttpStatus.OK).body(interviewerService.getAllScheduledInterviews(interviewerId));
    }
    
    
    @GetMapping("completedinterviews/{interviewerId}")
    public ResponseEntity<List<InterviewResponseDto>> getAllCompletedInterviews(@PathVariable String interviewerId){
        return ResponseEntity.status(HttpStatus.OK).body(interviewerService.getAllCompletedInterviews(interviewerId));
    }
	
	@PutMapping("availability/{empId}/available")
	public String updateAvailability(@PathVariable String empId, @RequestParam boolean flag) {
		if(interviewerService.updateAvailability(empId, flag)) {
			return "Availability updated successfully!";
		}
		return "Failed to update Availability";
	}
	
	
}
