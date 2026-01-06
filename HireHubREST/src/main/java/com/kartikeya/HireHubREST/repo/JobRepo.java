package com.kartikeya.HireHubREST.repo;


import com.kartikeya.HireHubREST.model.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;



@Repository
public interface JobRepo extends JpaRepository<JobPost,Integer>{

    List<JobPost> findByPostProfileContainingOrPostDescContaining(String postProfile,String postDesc);


}



//-------------------------------When we are not using JPA---------------------------------------


//@Repository
//public class JobRepo {
//
//    JobPost jobPost1 = new JobPost(101, "Java Developer", "Work on Spring", 5, List.of("Java", "Spring"));
//    JobPost jobPost2 = new JobPost(102, "Python Developer", "Work on Django", 5, List.of("Python", "Sql"));
//    JobPost jobPost3 = new JobPost(103, "Kotlin Developer", "Work on Jetpack Compose", 5, List.of("Koltin", "XML"));
//
//    List<JobPost> jobs=new ArrayList<>(Arrays.asList(jobPost1,jobPost2,jobPost3));
//
//
//
//    public List<JobPost> getAllJobs() {
//
//        return jobs;
//
//    }
//
//    public void addJob(JobPost job) {
//
//        System.out.println(jobs);
//        jobs.add(job);
//
//    }
//
//
//    public JobPost getJob(int i) {
//
//        for (JobPost job : jobs) {
//
//            if(job.getPostId() == i)
//                return job;
//        }
//            return null;
//        }
//
//    public void updateJob(JobPost job) {
//
//        for( JobPost job1 : jobs){
//
//            if(job.getPostId() == job1.getPostId()){
//
//                job1.setPostDesc(job.getPostDesc());
//                job1.setPostProfile(job.getPostProfile());
//                job1.setReqExperience(job.getReqExperience());
//                job1.setPostTechStack(job.getPostTechStack());
//            }
//
//        }
//    }
//
//    public void deleteJob(JobPost job) {
//
//        jobs.remove(job);
//
//    }
//}
