package com.jobportal.jobportal.repository;

import com.jobportal.jobportal.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import com.jobportal.jobportal.repository.UserRepository;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByEmail(String email);

}