package com.mindgate.main.repository.mapper;

import com.mindgate.main.domain.Job;
import com.mindgate.main.dto.JobDto;

public class JobMapper {
	public JobMapper() {
        // TODO Auto-generated constructor stub
    }
    
    public static Job mapToJonDescription(JobDto jobDto , Job  jobDomain) {
        jobDomain.setJobId(jobDto.getJobId());
        jobDomain.setJobTitle(jobDto.getJobTitle());
        jobDomain.setSkill1(jobDto.getSkill1());
        jobDomain.setSkill2(jobDto.getSkill2());
        jobDomain.setSkill3(jobDto.getSkill3());
        jobDomain.setSkill4(jobDto.getSkill4());
        jobDomain.setExperience(jobDto.getExperience());
        jobDomain.setIsPosted(jobDto.getIsPosted());
        jobDomain.setOpenings(jobDto.getOpenings());
        jobDomain.setCreatedDate(jobDto.getCreatedDate());
        
        return jobDomain;
    }
}
