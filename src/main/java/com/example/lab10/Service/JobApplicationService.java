package com.example.lab10.Service;

import com.example.lab10.Model.JobApplication;
import com.example.lab10.Repository.JobApplicationRepository;
import com.example.lab10.Repository.JobPostRepository;
import com.example.lab10.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobApplicationService {
    private final JobApplicationRepository jobApplicationRepository;
    private final UserRepository userRepository;
    private final JobPostRepository jobPostRepository;

    public List<JobApplication> getAllJobApplications(){
        return jobApplicationRepository.findAll();
    }

    public Boolean applyJobApplication(JobApplication jobApplication){
        boolean isUser = checkUserId(jobApplication.getUserId());
        boolean isPosted = checkPostId(jobApplication.getJobPostId());

        if(!isUser){
            return false;
        }
        if(!isPosted){
            return false;
        }

        jobApplicationRepository.save(jobApplication);
        return true;

    }

    public boolean deleteJobApplication(Integer id){
//         JobApplication jobApp = jobApplicationRepository.getById(id);

         boolean toDelete = jobApplicationRepository.findById(id).isPresent();

         if(!toDelete){
             return false;
         }

         JobApplication jobApp = jobApplicationRepository.getById(id);
         jobApplicationRepository.delete(jobApp);
         return true;

    }

    // by get repository of user
    public boolean checkUserId(Integer id){
        // we could use: ' jobPostRepository.findById(id).isPresent() '
        if(userRepository.getById(id).getId() == null){
            return true;
        }
        return false;
    }

    // by get repository of user
    public boolean checkPostId(Integer id){
        // we could use: ' jobPostRepository.findById(id).isPresent() '
        if(jobPostRepository.getById(id).getId() == null){
            return true;
        }
        return false;
    }
}
