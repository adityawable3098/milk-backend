package com.milk.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.milk.entity.User;
import com.milk.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User createEmployee(User user) {

        user.setRole("EMPLOYEE");      // assign employee role
        user.setStatus("ACTIVE");      // default status
        user.setWalletBalance(0.0);    // default wallet

        return userRepository.save(user);
    }
}