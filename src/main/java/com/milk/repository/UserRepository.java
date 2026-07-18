package com.milk.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.milk.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

    // Check if mobile already exists
    boolean existsByMobile(String mobile);

    // Find user by mobile (for login)
    User findByMobile(String mobile);

}