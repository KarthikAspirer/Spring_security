package com.spring.springSecurity.repository;

import com.spring.springSecurity.entity.Employee;
import com.spring.springSecurity.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository  extends JpaRepository<User, Long> {
    Optional<User> findByUserName(String userName);

    Optional<User> findByEmailAddress(String emailAddress);
}
