package org.example.lab10.Service;


import lombok.RequiredArgsConstructor;
import org.example.lab10.Model.JobPost;
import org.example.lab10.Model.User;
import org.example.lab10.Repository.JobPostRepository;
import org.example.lab10.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobPostService {

    private final JobPostRepository jobPostRepository;
    private final UserRepository userRepository;

    public List<JobPost> getAllJobPosts(){
        return jobPostRepository.findAll();
    }


    public Integer addNewJobPosts(Integer userId , JobPost jobPost){
        User userChecked = null;
        for (User u : userRepository.findAll()){
            if (u.getId().equals(userId)){
                 userChecked = u;
                 break;
            }
        }
        if (userChecked == null){
            return 1;
        }
        if (!userChecked.getRole().equalsIgnoreCase("employer")){
            return 2;
        }
        jobPostRepository.save(jobPost);
        return 0;
    }

    public Integer updateJopPosts(Integer id, Integer userId , JobPost jobPost){
       JobPost oldJobPost = jobPostRepository.getById(id);
        User checkUser = null;
        for (User u : userRepository.findAll()){
            if (u.getId().equals(userId)){
                checkUser = u;
                break;
            }
        }
        if (checkUser == null){
            return 1;
        }
        if (!checkUser.getRole().equalsIgnoreCase("employer")){
            return 2;
        }
        boolean checkJopPost = false;
        for (JobPost jp : jobPostRepository.findAll()){
            if (jp.getId().equals(id)){
                checkJopPost = true;
                break;
            }
        }
        if (!checkJopPost){
            return 3;
        }
        oldJobPost.setDescription(jobPost.getDescription());
        oldJobPost.setLocation(jobPost.getLocation());
        oldJobPost.setSalary(jobPost.getSalary());
        oldJobPost.setTitle(jobPost.getTitle());
        oldJobPost.setPostingData(jobPost.getPostingData());
        jobPostRepository.save(oldJobPost);
        return 0;
    }

    public Integer deleteJopPost(Integer userId , Integer id){
        JobPost deleted = jobPostRepository.getById(id);
        User checkUser = null;
        for (User u : userRepository.findAll()){
            if (u.getId().equals(userId)){
                checkUser = u;
                break;
            }
        }
        if (checkUser == null){
            return 1;
        }
        boolean checkJopPost = false;
        for (JobPost jp : jobPostRepository.findAll()){
            if (jp.getId().equals(id)){
                checkJopPost = true;
                break;
            }
        }
        if (!checkJopPost){
            return 2;
        }
        if (!checkUser.getRole().equalsIgnoreCase("employer")){
            return 3;
        }
        jobPostRepository.delete(deleted);
        return 0;
    }
}
