package com.milk;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.milk.entity.User;
import com.milk.repository.UserRepository;

@SpringBootApplication
public class MilkBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(MilkBackendApplication.class, args);
    }
//    @Bean
//    CommandLineRunner init(UserRepository repo) {
//        return args -> {
//
//            if (!repo.existsByUsername("admin")) {
//                repo.save(new User("admin", "admin123", "ADMIN"));
//            }
//
//            if (!repo.existsByUsername("adu")) {
//                repo.save(new User("adu", "123", "EMPLOYEE"));
//            }
//        };
//    }

}
