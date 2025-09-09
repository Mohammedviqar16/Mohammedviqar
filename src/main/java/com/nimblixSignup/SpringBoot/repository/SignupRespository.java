package com.nimblixSignup.SpringBoot.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nimblixSignup.SpringBoot.module.User;

@Repository
public interface SignupRespository extends JpaRepository<User, String> {

}
