package org.example.lab10.Repository;

import org.example.lab10.Model.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobPostRepository extends JpaRepository<JobPost , Integer> {

}
