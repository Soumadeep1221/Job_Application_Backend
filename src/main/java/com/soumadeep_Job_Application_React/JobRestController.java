package com.soumadeep_Job_Application_React;

import com.soumadeep_Job_Application_React.Model.JobPost;
import com.soumadeep_Job_Application_React.Service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
//import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class JobRestController {

    @Autowired
    private JobService service;

    @GetMapping(path = "JobPosts", produces = {"application/json"}) // Generally we don't do content negotiation
//    @ResponseBody
    public List<JobPost> viewalljobs()
    {
        return service.getAllJobs();
    }

    @GetMapping("JobPost/{postId}")
//    @GetMapping("JobPost/{postId}/{something}") // Name inside the path variable make sense when we have multiple variable to select
    public JobPost viewjob(@PathVariable("postId") int postId)
    {
        return service.getJob(postId);
    }

    @GetMapping("JobPost/keyword/{keyword}")
    public List<JobPost> viewJobByKeyword(@PathVariable("keyword") String keyword)
    {
        return service.viewJobByKeyword(keyword);
    }

    @PostMapping(path = "JobPost", consumes = {"application/json"}) // Generally we don't do content negotiation
    public JobPost addJob(@RequestBody JobPost jobPost)
    {
        service.addJob(jobPost);
        return service.getJob(jobPost.getPostId()); // Returning this value to confirm that data got insert in the collection
    }

    @PutMapping("JobPost")
    public JobPost updateJob(@RequestBody JobPost jobPost)
    {
        service.updateJob(jobPost);
        return service.getJob(jobPost.getPostId());
    }

    @DeleteMapping("JobPost/{postId}")
    public String deleteJob(@PathVariable int postId)
    {
        if(service.deleteJob(postId))
            return "Deleted Successfully";
        return "No such Job post is present";
    }

    @GetMapping("JobPosts/load")
    public String load()
    {
        service.load();
        return "Success";
    }

}
