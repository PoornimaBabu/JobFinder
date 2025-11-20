package com.luna.JobFinder.service;

import com.luna.JobFinder.model.JobPost;
import com.luna.JobFinder.repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {
    @Autowired
    private JobRepo jobRepo;

    public List<JobPost> findAllJobs(){
        return jobRepo.findAllJobs();
    }

    public void addJob(JobPost job){
        jobRepo.addJob(job);
    }
}
