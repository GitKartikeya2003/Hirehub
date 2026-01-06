package com.kartikeya.HireHubREST;

import com.kartikeya.HireHubREST.model.JobPost;
import com.kartikeya.HireHubREST.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@org.springframework.web.bind.annotation.RestController
@CrossOrigin(origins = "http://localhost:3000") //to connect frontend with the backend we use this
                    // (here with Spring we have local host port no 8880 but in react port no 3000 if we dont use cross origin then this will show network error )
public class RestController {


    @Autowired
    private JobService jobService;


    @GetMapping("jobPosts")
    @ResponseBody
    public List<JobPost> getAllJobs() {
        return jobService.getAllJobs();
    }


    @GetMapping("jobPost/{postId}")
    public JobPost getJob(@PathVariable("postId") int postId){

                return jobService.getJob(postId);


    }       //this how we make urls dynamically using @PathVariable



    @PostMapping("jobPost")     //We have no problem while having same name because earlier     we were using get but here we were using Post
    public JobPost addJob(@RequestBody JobPost job){

        jobService.addJob(job);
        return jobService.getJob(job.getPostId());  //this is the correct to return
                                                    //this will actually show that you have stored the data somewhere

        //return job;      //this is wrong way here...you are returning the what was in the parameter this doest tell if we have
                            //stored the data successfully  in the database or not
    }


    @PutMapping("jobPost")
    public JobPost updatejob(@RequestBody JobPost job){

        jobService.updateJob(job);
        return jobService.getJob(job.getPostId());

    }

    @DeleteMapping("jobPost")
    public void deleteJob(@RequestBody JobPost job){

        jobService.deleteJob(job);
    }


    @GetMapping("load")
    public String loadData(){

        jobService.load();
        return "success";
    }


    @GetMapping("jobPosts/keyword/{keyword}")
    public List<JobPost> SearchByKeyword(@PathVariable("keyword") String keyword){      //● @PathVariable("keyword") String keyword: Captures the keyword from the
                                                                                        //                                                                 URL path.

        return jobService.search(keyword);

    }


}
