package com.example.lab10.Controller;

import com.example.lab10.Api.ApiResponse;
import com.example.lab10.Model.JobApplication;
import com.example.lab10.Service.JobApplicationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/job-application")
@RequiredArgsConstructor
public class JobApplicationController {


    private final JobApplicationService jobApplicationService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllApplications() {
        return ResponseEntity.status(200).body(jobApplicationService.getAllJobApplications());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addApplication(@Valid @RequestBody JobApplication jobApplication, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        boolean isAdded = jobApplicationService.applyJobApplication(jobApplication);
        if (!isAdded) {
            return ResponseEntity.status(400).body(new ApiResponse("Invalid user ID or job post ID"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Job application submitted successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteApplication(@PathVariable Integer id) {
        boolean isDeleted = jobApplicationService.deleteJobApplication(id);

        if (isDeleted) {
            return ResponseEntity.status(200).body(new ApiResponse("Job application deleted successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Job application ID not found"));
    }
}
