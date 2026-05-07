package com.jobportal.jobportal.controller;

import com.jobportal.jobportal.model.Job;
import com.jobportal.jobportal.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.jobportal.jobportal.model.User;
import com.jobportal.jobportal.repository.UserRepository;
import com.jobportal.jobportal.dto.UserResponse;

import java.util.List;

@RestController
@RequestMapping("/jobs")
@CrossOrigin
public class JobController {

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private UserRepository userRepository;

    // Create Job
    @PostMapping
    public Job createJob(@RequestBody Job job) {
        return jobRepository.save(job);
    }

    // Get All Jobs
    @GetMapping
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    @GetMapping("/search")
    public List<Job> searchJobs(@RequestParam String location) {
        return jobRepository.findByLocation(location);
    }

    @GetMapping("/filter")
    public List<Job> filterJobs(@RequestParam double minSalary) {
        return jobRepository.findBySalaryGreaterThanEqual(minSalary);
    }

    @GetMapping("/filter-range")
    public List<Job> filterByRange(@RequestParam double min, @RequestParam double max) {
        return jobRepository.findBySalaryBetween(min, max);
    }

    // ✅ APPLY JOB (MOVE INSIDE CLASS)
    @PostMapping("/apply")
    public UserResponse applyJob(@RequestParam Long userId, @RequestParam Long jobId) {

        User user = userRepository.findById(userId).orElseThrow();
        Job job = jobRepository.findById(jobId).orElseThrow();
        if (user.getAppliedJobs().contains(job)) {
            throw new RuntimeException("You already applied to this job");
        }
        user.getAppliedJobs().add(job);
        User updatedUser = userRepository.save(user);

        return new UserResponse(
                updatedUser.getId(),
                updatedUser.getName(),
                updatedUser.getEmail(),
                updatedUser.getRole()
        );
    }
}