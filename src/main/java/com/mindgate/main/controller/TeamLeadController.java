package com.mindgate.main.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mindgate.main.constant.ResponseConstants;
import com.mindgate.main.domain.Job;
import com.mindgate.main.dto.InsertUpdateDto;
import com.mindgate.main.dto.JobDto;
import com.mindgate.main.dto.OutputResponseDto;
import com.mindgate.main.dto.ProjectDto;
import com.mindgate.main.dto.ResponseDto;
import com.mindgate.main.service.TeamLeadService;
import com.mindgate.main.service.UserLoginService;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@Validated
@RestController
@RequestMapping("teamleader")
@CrossOrigin("http://localhost:4200")
public class TeamLeadController {

//	OutputResponseDto OutputResponseDto;
    TeamLeadService teamLeadService;
    
    public TeamLeadController(TeamLeadService teamLeadService) {
	this.teamLeadService = teamLeadService;
    }

	@GetMapping("/alljobs/{teamLeadId}")
    public ResponseEntity<List<JobDto>> fetchAlljobs(@PathVariable String teamLeadId){
//        String teamLeadId = jobDescription.getTeamLeadId();    
        System.out.println("teamLeadId===>"+teamLeadId);
        return ResponseEntity.status(HttpStatus.OK).body(teamLeadService.getAllJob(teamLeadId));
    }
    
    @GetMapping("/getjob/{jobId}")
    public ResponseEntity<Job> getJobByJobId(@PathVariable String jobId){
        System.out.println("jobId===>"+jobId);
        return ResponseEntity.status(HttpStatus.OK).body(teamLeadService.getJobByJobId(jobId));
        
    }

    @PostMapping("/addjob")
    public ResponseEntity<InsertUpdateDto> addJob( @RequestBody Job job){
        String response = teamLeadService.addJob(job);
        return ResponseEntity.status(HttpStatus.CREATED).body(new InsertUpdateDto(ResponseConstants.STATUS_201,ResponseConstants.STATUS_201_MESSAGE +""+ response));
        }
    
    @PutMapping("/updatejob")
    public ResponseEntity<InsertUpdateDto> updateJob( @RequestBody JobDto jobDto){
        String response = teamLeadService.updateJob(jobDto);
        return ResponseEntity.status(HttpStatus.OK).body(new InsertUpdateDto(ResponseConstants.STATUS_201_UPDATE, ResponseConstants.STATUS_201_MESSAGE_UPDATE + " "+response));
    }
    
    @GetMapping("/getProject/{teamLeadId}")
    public ResponseEntity<ProjectDto> getProject(@PathVariable String teamLeadId){
        return ResponseEntity.status(HttpStatus.OK).body(teamLeadService.getAllProjectForTl(teamLeadId));
        
    }
	
}
