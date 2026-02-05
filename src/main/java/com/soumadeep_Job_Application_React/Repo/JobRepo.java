package com.soumadeep_Job_Application_React.Repo;

import com.soumadeep_Job_Application_React.Model.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Repository
public interface JobRepo extends JpaRepository<JobPost,Integer> {

    List<JobPost> findByPostProfileContainingOrPostDescContaining(String postProfile,String postDesc);


//    public void addJob(JobPost jobPost)
//    {
//        jobs.add(jobPost);
//    }
//
//    public List<JobPost> getAllJobs()
//    {
//        return jobs;
//    }
//
//    public JobPost getJob(int postId) {
//
//        for(JobPost job:jobs)
//        {
//            if(job.getPostId()==postId)
//                return job;
//        }
//        return null;
//    }
//
//    public void updateJob(JobPost jobPost) {
//        for(JobPost job:jobs)
//        {
//            if(job.getPostId()==jobPost.getPostId())
//            {
//                job.setPostDesc(jobPost.getPostDesc());
//                job.setPostProfile(jobPost.getPostProfile());
//                job.setReqExperience(jobPost.getReqExperience());
//                job.setPostTechStack(jobPost.getPostTechStack());
//            }
//        }
//    }
//
//    public boolean deleteJob(int postId) {
//        return jobs.removeIf(job -> job.getPostId()==postId);
//    }
}
