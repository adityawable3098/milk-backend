package com.milk.controller;

import com.milk.entity.User;
import com.milk.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = {
	    "http://localhost:5173",
	    "https://milk-frontend-chi.vercel.app"
	})
public class AdminController {

    @Autowired
    private UserRepository userRepository;

    // Create Employee
    @PostMapping("/createEmployee")
    public User createEmployee(@RequestBody User user) {

        user.setRole("EMPLOYEE");
        user.setStatus("ACTIVE");
        user.setWalletBalance(0.0);

        return userRepository.save(user);
    }

    // Get Employees
    @GetMapping("/employees")
    public List<User> getEmployees() {

        return userRepository.findAll()
                .stream()
                .filter(u -> "EMPLOYEE".equalsIgnoreCase(u.getRole()))
                .toList();
    }

    // Delete Employee
    @DeleteMapping("/deleteEmployee/{id}")
    public String deleteEmployee(@PathVariable Integer id) {

        userRepository.deleteById(id);

        return "Employee deleted";
    }

    // Disable Employee
    @PutMapping("/disableEmployee/{id}")
    public String disableEmployee(@PathVariable Integer id) {

        User user = userRepository.findById(id).orElseThrow();

        user.setStatus("DISABLED");

        userRepository.save(user);

        return "Employee disabled";
    }

    // Reset Password
    @PutMapping("/resetPassword/{id}")
    public String resetPassword(@PathVariable Integer id,
                                @RequestBody Map<String, String> body) {

        User user = userRepository.findById(id).orElseThrow();

        user.setPassword(body.get("password"));

        userRepository.save(user);

        return "Password updated";
    }
    //enable employye
    @PutMapping("/enableEmployee/{id}")
    public String enableEmployee(@PathVariable Integer id){

        User user = userRepository.findById(id).orElseThrow();

        user.setStatus("ACTIVE");

        userRepository.save(user);

        return "Employee Enabled";
    }
}