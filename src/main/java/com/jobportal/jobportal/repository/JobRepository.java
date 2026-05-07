package com.jobportal.jobportal.repository;

import com.jobportal.jobportal.model.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface JobRepository extends JpaRepository<Job, Long> {

    List<Job> findByLocation(String location);
    List<Job> findBySalaryGreaterThanEqual(double salary);
    List<Job> findBySalaryBetween(double min, double max);

}