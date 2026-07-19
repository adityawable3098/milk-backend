package com.milk.controller;

import com.milk.dto.LoginRequest;
import com.milk.entity.User;
import com.milk.repository.UserRepository;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = {
	    "http://localhost:5173",
	    "https://milk-frontend-chi.vercel.app"
	})
public class AuthController {

    @Autowired
    private UserRepository userRepo;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {

        // Find user by mobile
        User user = userRepo.findByMobile(req.getMobile());

        if (user == null) {
            return ResponseEntity.status(401).body("User not found");
        }

        // Check password
        if (!user.getPassword().equals(req.getPassword())) {
            return ResponseEntity.status(401).body("Invalid password");
        }

        return ResponseEntity.ok(Map.of(
                "mobile", user.getMobile(),
                "role", user.getRole()
        ));
    }
}