package com.raghav.spring_data_rest_demo.repo;

import com.raghav.spring_data_rest_demo.model.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.stereotype.Repository;

@RepositoryRestResource
public interface JobRepo extends JpaRepository<JobPost, Integer> {

}
