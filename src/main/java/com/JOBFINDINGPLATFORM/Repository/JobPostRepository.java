package com.JOBFINDINGPLATFORM.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.JOBFINDINGPLATFORM.Enum.JobType;
import com.JOBFINDINGPLATFORM.entity.JobPost;

@Repository

public interface JobPostRepository extends JpaRepository<JobPost,Long>{
	List<JobPost>findByPostedBy(String postedBy);
	List<JobPost>findByCompanyName(String companyName);
	List<JobPost>findByJobTitle(String JobTitle);
	List<JobPost>findByJobType(JobType jobType);
	List<JobPost>findByJobLocation(String jobLocation);
	List<JobPost>findByRemote(String Remote);
}
