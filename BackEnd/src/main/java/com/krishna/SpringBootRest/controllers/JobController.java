package com.krishna.SpringBootRest.controllers;

import com.krishna.SpringBootRest.model.JobPost;
import com.krishna.SpringBootRest.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins="http://localhost:3000")
@RestController
public class JobController
{
    @Autowired
    private JobService service;
    @PostMapping(path="jobposts",consumes={"application/xml"})
    public int jobposts(@RequestBody JobPost jobPost)
    {
        service.addJob(jobPost);
        return jobPost.getPostId();
    }
    @GetMapping("load")
    public void loadData()
    {
        service.load();
    }
    @GetMapping("jobPosts/keyword/{keyword}")
    public List<JobPost> searchByKeyword(@PathVariable("keyword") String keyword)
    {
        return service.search(keyword);
    }
    //@ResponseBody
    @GetMapping(path="jobposts",produces={"application/json"})
    public List<JobPost> viewJobs(Model m)
    {
        m.addAttribute("jobPosts",service.allJobs());
        return service.allJobs();
    }
    @GetMapping("jobposts/{postId}")
    public JobPost getJob(@PathVariable("postId") int postId)
    {
        return service.getJob(postId);
    }
    @PutMapping("jobposts")
    public JobPost updateJob(@RequestBody JobPost jobPost)
    {
        return service.updateJob(jobPost);
    }
    @DeleteMapping("jobposts/{postId}")
    public void deleteJob(@PathVariable("postId") int postId)
    {
        service.deleteJob(postId);
    }
}
