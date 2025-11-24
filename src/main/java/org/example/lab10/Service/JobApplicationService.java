package org.example.lab10.Service;


import lombok.RequiredArgsConstructor;
import org.example.lab10.Model.JobApplication;
import org.example.lab10.Model.JobPost;
import org.example.lab10.Model.User;
import org.example.lab10.Repository.JobApplicationRepository;
import org.example.lab10.Repository.JobPostRepository;
import org.example.lab10.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobApplicationService {

    private final JobApplicationRepository jobApplicationRepository;
    private final JobPostRepository jobPostRepository;
    private final UserRepository userRepository;

    public List<JobApplication> getAllJobApp(){
        return jobApplicationRepository.findAll();
    }

    public Integer applyForJob(JobApplication jobApplication){
        JobPost checkJobPost = null;
        User user = null;
        for (User u : userRepository.findAll()){
            if (u.getId().equals(jobApplication.getUserId())){
                user = u;
                break;
            }
        }
        if (user == null){
            return 1;
        }
        if (!user.getRole().equalsIgnoreCase("job_seeker")){
            return 2;
        }
        for (JobPost jp : jobPostRepository.findAll()){
            if (jp.getId().equals(jobApplication.getJobPostId())){
                checkJobPost = jp;
                break;
            }
        }
        if (checkJobPost == null){
            return 3;
        }
        jobApplicationRepository.save(jobApplication);
        return 0;
    }


    public Integer withdrawJobApplication(Integer userId , Integer id){
        JobApplication deleted = jobApplicationRepository.getById(id);
        User userCheck = null;
        for (User u : userRepository.findAll()){
            if (u.getId().equals(userId)){
                userCheck = u;
                break;
            }
        }
        if (userCheck == null){
            return 1;
        }
        if (!userCheck.getRole().equalsIgnoreCase("job_seeker")){
            return 2;
        }
        boolean checkJobApplication = false;
        for (JobApplication jp : jobApplicationRepository.findAll()){
            if (jp.getId().equals(id)){
                checkJobApplication = true;
                break;
            }
        }
        if (!checkJobApplication){
            return 3;
        }
        jobApplicationRepository.delete(deleted);
        return 0;
    }

}
