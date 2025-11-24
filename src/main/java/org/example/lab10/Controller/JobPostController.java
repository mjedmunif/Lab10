package org.example.lab10.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.lab10.Api.ApiResponse;
import org.example.lab10.Model.JobPost;
import org.example.lab10.Service.JobPostService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/jobPost")
public class JobPostController {

    private final JobPostService jobPostService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllJobPost(){
        return ResponseEntity.status(200).body(jobPostService.getAllJobPosts());
    }

    @PostMapping("/add/{userId}")
    public ResponseEntity<?> addNewJobPost(@PathVariable Integer userId , @RequestBody @Valid JobPost jobPost , Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        int checked = jobPostService.addNewJobPosts(userId, jobPost);
        if (checked == 1 ){
            return ResponseEntity.status(404).body(new ApiResponse("user not found"));
        }
        if (checked == 2){
            return ResponseEntity.status(400).body(new ApiResponse("You do not have permission to post the job"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("added job post successfully"));
    }


    @PutMapping("/update/{userId}/{id}")
    public ResponseEntity<?> updateJobPost(@PathVariable Integer id , @PathVariable Integer userId , @RequestBody @Valid JobPost jobPost , Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        int checked = jobPostService.updateJopPosts(id, userId, jobPost);
        if (checked == 1){
            return ResponseEntity.status(404).body(new ApiResponse("user not found"));
        }
        if (checked == 2){
            return ResponseEntity.status(400).body(new ApiResponse("You do not have permission to update the job"));
        }
        if (checked == 3){
            return ResponseEntity.status(404).body(new ApiResponse("job post not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("updated Job post successfully"));
    }

    @DeleteMapping("/delete/{userId}/{id}")
    public ResponseEntity<?> deleteJobPost(@PathVariable Integer userId , @PathVariable Integer id){
        int deleted = jobPostService.deleteJopPost(userId, id);
        if (deleted == 1){
            return ResponseEntity.status(404).body(new ApiResponse("user not found"));
        }
        if (deleted == 2){
            return ResponseEntity.status(404).body(new ApiResponse("job post not found"));
        }
        if (deleted == 3){
            return ResponseEntity.status(404).body(new ApiResponse("You do not have permission to delete the job"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("deleted job post successfully"));
    }
}
