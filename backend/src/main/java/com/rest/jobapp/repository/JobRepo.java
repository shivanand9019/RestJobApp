package com.rest.jobapp.repository;

import com.rest.jobapp.model.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobRepo extends JpaRepository<JobPost,Integer> {
    List<JobPost> findByPostProfileContainingAndPostDescContaining(String postProfile, String postDesc);

}



/*


public List<JobPost> getAllJobs(){
    return  jobs;
}

public void addJobs(JobPost job){
    jobs.add(job);

}

public JobPost getJob(int postId) {

    for(JobPost job: jobs){
        if(job.getPostId()==postId){
            return job;
        }
    }
    return null;
}

public JobPost updatejob(JobPost jobPost) {
    for(JobPost jobPost1:jobs){
        if(jobPost1.getPostId()==jobPost.getPostId()){
            jobPost1.setPostDesc(jobPost.getPostDesc());
            jobPost1.setPostProfile(jobPost.getPostProfile());
            jobPost1.setPostTechStack(jobPost.getPostTechStack());
            jobPost1.setReqExperience(jobPost.getReqExperience());

        }
    }
    return jobPost;
}

public void deleteJobPost(int postId) {
    jobs.removeIf(jobPost -> jobPost.getPostId() == postId);
}*/