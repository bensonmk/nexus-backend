package com.bmk.nexus.controller;

import com.bmk.nexus.dto.request.CreateJobApplicationRequestDto;
import com.bmk.nexus.dto.request.UpdateJobApplicationRequestDto;
import com.bmk.nexus.dto.response.JobApplicationResponseDto;
import com.bmk.nexus.entity.JobApplication;
import com.bmk.nexus.mapper.JobApplicationMapper;
import com.bmk.nexus.service.JobApplicationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/job-applications")
public class JobApplicationController {


    private final JobApplicationService jobApplicationService;
    private final JobApplicationMapper jobApplicationMapper;

    public JobApplicationController(
            JobApplicationService jobApplicationService,
            JobApplicationMapper jobApplicationMapper
    ) {
        this.jobApplicationService = jobApplicationService;
        this.jobApplicationMapper = jobApplicationMapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public JobApplicationResponseDto createJobApplication(
            @Valid @RequestBody CreateJobApplicationRequestDto requestDto,
            Authentication authentication
    ) {

        JobApplication jobApplication = jobApplicationService.createJobApplication(
                requestDto,
                authentication.getName()
        );

        return jobApplicationMapper.toResponseDto(jobApplication);
    }

    @GetMapping("/{id}")
    public JobApplicationResponseDto getJobApplication(@PathVariable Long id, Authentication authentication) {

        JobApplication jobApplication = jobApplicationService.getJobApplicationForUser(id, authentication.getName());

        return jobApplicationMapper.toResponseDto(jobApplication);
    }

    @GetMapping
    public List<JobApplicationResponseDto> getJobApplications(Authentication authentication) {

        List<JobApplication> jobApplications = jobApplicationService.getJobApplicationsForUser(authentication.getName());

        return jobApplicationMapper.toResponseDto(jobApplications);
    }

    @PatchMapping("/{id}")
    public JobApplicationResponseDto updateJobApplication(
            @PathVariable Long id,
            @Valid @RequestBody UpdateJobApplicationRequestDto requestDto,
            Authentication authentication
    ) {

        JobApplication jobApplication = jobApplicationService.updateJobApplication(
                id,
                requestDto,
                authentication.getName()
        );

        return jobApplicationMapper.toResponseDto(jobApplication);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJobApplication(@PathVariable Long id, Authentication authentication) {

        jobApplicationService.deleteJobApplication(id, authentication.getName());

        return ResponseEntity.noContent().build();
    }
}