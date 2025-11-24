package org.example.lab10.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.lab10.Api.ApiResponse;
import org.example.lab10.Model.JobApplication;
import org.example.lab10.Service.JobApplicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/jobApplication")
@RequiredArgsConstructor
public class JobApplicationController {

    private final JobApplicationService jobApplicationService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllJobApp(){
        return ResponseEntity.status(200).body(jobApplicationService.getAllJobApp());
    }

    @PostMapping("/add")
    public ResponseEntity<?> applyForJob(@RequestBody @Valid JobApplication jobApplication , Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        int checked = jobApplicationService.applyForJob(jobApplication);
        if (checked == 1){
            return ResponseEntity.status(404).body(new ApiResponse("user not found"));
        }
        if (checked == 2){
            return ResponseEntity.status(400).body(new ApiResponse("you has already job"));
        }
        if (checked == 3){
            return ResponseEntity.status(404).body(new ApiResponse("job post not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("apply successful"));
    }

    @DeleteMapping("withdraw/{userId}/{id}")
    public ResponseEntity<?> withdrawJobApplication(@PathVariable Integer userId , @PathVariable Integer id){
        int checked = jobApplicationService.withdrawJobApplication(userId, id);
        if (checked == 1){
            return ResponseEntity.status(404).body(new ApiResponse("user not found"));
        }
        if (checked == 2){
            return ResponseEntity.status(400).body(new ApiResponse("withdraw only by job seeker"));
        }
        if (checked == 3){
            return ResponseEntity.status(404).body(new ApiResponse("Job application not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("withdrawal successfully"));
    }
}
