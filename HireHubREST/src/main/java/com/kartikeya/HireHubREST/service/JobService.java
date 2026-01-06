package com.kartikeya.HireHubREST.service;

import com.kartikeya.HireHubREST.model.JobPost;
import com.kartikeya.HireHubREST.repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


@Service
public class JobService {




    @Autowired
    private JobRepo repo;
//--------------------------When we are using  Spring JPA--------------------------


    public void addJob(JobPost jobPost) {

        repo.save(jobPost);

    }


    public List<JobPost> getAllJobs() {

        return repo.findAll();
    }

    public JobPost getJob(int id) {

        return repo.findById(id).orElse(null);
    }

    public void updateJob(JobPost job) {

        repo.save(job);
    }

    public void deleteJob(JobPost job) {

        repo.delete(job);
    }

    public void load() {

        JobPost jobPost1 = new JobPost(101, "Java Developer", "Work on Spring", 5, List.of("Java", "Spring","API"));
        JobPost jobPost2 = new JobPost(102, "API Developer", "Work on Django", 5, List.of("Python", "Sql","API"));
        JobPost jobPost3 = new JobPost(103, "Kotlin Developer", "Work on Jetpack compose Also have good knowledge on API Development", 5, List.of("Kotlin", "XML","API"));

        List<JobPost> jobs = new ArrayList<>(Arrays.asList(jobPost1, jobPost2, jobPost3));//these are just dummy data
        repo.saveAll(jobs);

    }

    public List<JobPost> search(String keyword) {

        return repo.findByPostProfileContainingOrPostDescContaining(keyword,keyword);
    }


//----------------------When we are not using Spring DATA JPA -----------------------------


//    public void addJob(JobPost jobPost) {
//
//        repo.addJob(jobPost);
//
//    }
//
//
//    public List<JobPost> getAllJobs(){
//
//    return repo.getAllJobs();
//    }
//
//    public JobPost getJob(int id) {
//
//        return repo.getJob(id);
//    }
//
//    public void updateJob(JobPost job) {
//
//        repo.updateJob(job);
//    }
//
//    public void deleteJob(JobPost job) {
//
//        repo.deleteJob(job);
//    }
}
