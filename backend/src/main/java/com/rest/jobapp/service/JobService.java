package com.rest.jobapp.service;

import com.rest.jobapp.model.JobPost;
import com.rest.jobapp.repository.JobRepo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
@Service
public class JobService {

    private final JobRepo jobRepo;

    public JobService(JobRepo jobRepo) {
        this.jobRepo = jobRepo;
    }

    public void addJob(JobPost jobPost){
        jobRepo.save(jobPost);

    }

    public List<JobPost> getAllJobs(){
//        int num =  10 /0;

        return jobRepo.findAll();
    }

    public JobPost getJob(int postId) {
        return jobRepo.findById(postId).orElse(new JobPost());
    }

    public void deleteJobPost(int postId) {
        jobRepo.deleteById(postId);
    }

    public JobPost updateJob(JobPost jobPost) {

        return jobRepo.save(jobPost);
    }
//    public void load(){
//        List<JobPost> jobs = new ArrayList<>(
//                Arrays.asList(
//                        new JobPost(
//                                1,
//                                "Java Developer",
//                                "Backend development using Java and Spring Boot",
//                                3,
//                                Arrays.asList("Java", "Spring Boot", "Hibernate", "MySQL")
//                        ),
//                        new JobPost(
//                                2,
//                                "Frontend Developer",
//                                "UI development using modern frontend frameworks",
//                                2,
//                                Arrays.asList("HTML", "CSS", "JavaScript", "React")
//                        ),
//                        new JobPost(
//                                3,
//                                "Full Stack Developer",
//                                "Handles both frontend and backend tasks",
//                                4,
//                                Arrays.asList("Java", "Spring Boot", "React", "MongoDB")
//                        ),
//                        new JobPost(
//                                4,
//                                "Data Analyst",
//                                "Data analysis and business reporting",
//                                1,
//                                Arrays.asList("Python", "SQL", "Excel", "Power BI")
//                        ),
//                        new JobPost(
//                                5,
//                                "DevOps Engineer",
//                                "CI/CD and cloud infrastructure management",
//                                5,
//                                Arrays.asList("AWS", "Docker", "Kubernetes", "Jenkins")
//                        )
//                )
//        );
//      jobRepo.saveAll(jobs);
//    }

    public List<JobPost> searchByKeyword(String keyword) {
        return jobRepo.findByPostProfileContainingAndPostDescContaining(keyword,keyword);
    }
}
