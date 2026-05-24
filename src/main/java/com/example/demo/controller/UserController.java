package com.example.demo.controller;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserRepository repository;

    @PostMapping("/register")
    public User saveUser(@RequestBody User user) {
        return repository.save(user);
    }

    @GetMapping
    public List<User> getAllUsers() {
        return repository.findAll();
    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {

        User dbUser = repository.findByEmail(user.getEmail());

        if (dbUser != null &&
                dbUser.getPassword().equals(user.getPassword())) {

            return "Login Successful";
        }

        return "Invalid Email or Password";
    }

    @DeleteMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id) {

        if (!repository.existsById(id)) {
            return "User not found";
        }

        repository.deleteById(id);

        return "User deleted successfully";
    }
}