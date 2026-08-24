package com.bmk.nexus.service;

import com.bmk.nexus.dto.request.CreateJobApplicationRequestDto;
import com.bmk.nexus.dto.request.UpdateJobApplicationRequestDto;
import com.bmk.nexus.entity.JobApplication;
import com.bmk.nexus.entity.User;
import com.bmk.nexus.exception.JobApplicationNotFoundException;
import com.bmk.nexus.exception.UserNotFoundException;
import com.bmk.nexus.mapper.JobApplicationMapper;
import com.bmk.nexus.repository.JobApplicationRepository;
import com.bmk.nexus.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobApplicationService {

    private final JobApplicationRepository jobApplicationRepository;
    private final UserRepository userRepository;
    private final JobApplicationMapper jobApplicationMapper;

    public JobApplicationService(JobApplicationRepository jobApplicationRepository, UserRepository userRepository, JobApplicationMapper jobApplicationMapper) {
        this.jobApplicationRepository = jobApplicationRepository;
        this.userRepository = userRepository;
        this.jobApplicationMapper = jobApplicationMapper;

    }


    private User getUserOrThrow(String email) {

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("User not found"));
    }

    private JobApplication getJobApplicationForUserOrThrow(Long id, Long userId) {

        return jobApplicationRepository
                .findByIdAndUserId(id, userId)
                .orElseThrow(() -> new JobApplicationNotFoundException(
                        "Job application not found"
                ));
    }

    public JobApplication createJobApplication(CreateJobApplicationRequestDto requestDto, String email) {

        User user = getUserOrThrow(email);
        JobApplication jobApplication = jobApplicationMapper.toEntity(requestDto, user);

        return jobApplicationRepository.save(jobApplication);
    }

    public JobApplication getJobApplicationForUser(Long id, String email) {

        User user = getUserOrThrow(email);

        return getJobApplicationForUserOrThrow(id, user.getId());
    }

    public List<JobApplication> getJobApplicationsForUser(String email) {

        User user = getUserOrThrow(email);

        return jobApplicationRepository.findAllByUserId(user.getId());
    }

    public JobApplication updateJobApplication(Long id, UpdateJobApplicationRequestDto requestDto, String email) {

        User user = getUserOrThrow(email);
        JobApplication jobApplication = getJobApplicationForUserOrThrow(id, user.getId());

        jobApplicationMapper.updateEntity(requestDto, jobApplication);

        return jobApplicationRepository.save(jobApplication);
    }

    public void deleteJobApplication(Long id, String email) {

        User user = getUserOrThrow(email);
        JobApplication jobApplication = getJobApplicationForUserOrThrow(id, user.getId());

        jobApplicationRepository.delete(jobApplication);
    }
}
