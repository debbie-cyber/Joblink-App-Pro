package com.niit.JobLink.controller;

import com.niit.JobLink.model.Job;
import com.niit.JobLink.service.JobService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/jobs")
public class JobController {

        private final JobService jobService;

        public JobController(JobService jobService) {
            this.jobService = jobService;
        }

        @GetMapping("/api/jobs")
        public List<Job> getJobsApi() {
            return jobService.getAllJobs();
        }
    }