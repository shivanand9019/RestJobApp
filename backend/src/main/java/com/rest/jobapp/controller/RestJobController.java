package com.rest.jobapp.controller;

import com.rest.jobapp.model.JobPost;
import com.rest.jobapp.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin("http://localhost:5173/")
public  class RestJobController {
@Autowired
private JobService service;
    @GetMapping("jobPosts")
//    @ResponseBody--> only when used @Controller
    public List<JobPost> jobPosts (){
        return service.getAllJobs();

    }

    // for single job
    @GetMapping("/jobPost/{postId}")
    public JobPost jobPost(@PathVariable("postId") int postId){

        return service.getJob(postId);
    }

    @PostMapping("addJob")
    public void addJob(@RequestBody JobPost jobPost) {

        service.addJob(jobPost);
    }
        @DeleteMapping("deleteJob/{postId}")
        public String deleteJob(@PathVariable("postId") int postId){
            service.deleteJobPost(postId);
            return "Deleted";
            }
            @PutMapping("jobPost")
            public JobPost updateJob(@RequestBody JobPost jobPost){
        return service.updateJob(jobPost);
            }
//@GetMapping("load")
//    public String load(){
//    service.load();
//        return "Success";
//}
@GetMapping("jobpost/keyword/{keyword}")
    public List<JobPost> searchByKeword(@PathVariable("keyword") String keyword){
        return service.searchByKeyword(keyword);
}

}