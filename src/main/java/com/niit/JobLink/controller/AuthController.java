package com.niit.JobLink.controller;

import com.niit.JobLink.service.JobService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

    @Controller
    public class AuthController {

        private final JobService jobService;

        public AuthController(JobService jobService) {
            this.jobService = jobService;
        }
//
        @GetMapping("/")
        public String showLoginPage() {
            return "login";
        }

        @GetMapping("/login")  // ← add this
        public String showLoginPageAlt() {
            return "login";
        }

        @PostMapping("/login")
        public String login(@RequestParam String username, @RequestParam String password) {
            if (jobService.authenticate(username, password)) {
                return "redirect:/dashboard";
            }
            return "redirect:/?error=true";
        }
    }

