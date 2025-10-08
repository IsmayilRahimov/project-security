package org.example.projectsecurity.controller;

import lombok.RequiredArgsConstructor;
import org.example.projectsecurity.model.User;
import org.example.projectsecurity.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor

public class AuthController {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/signup")
    public String signup() {
        return "Signup";
    }

    @PostMapping("/signup")

    public String signup(@RequestParam String username, @RequestParam String password) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole("USER");
        userRepository.save(user);
        return "Signup";
    }

    @GetMapping("/login")
    public String loginForm() {
        return "Login";
    }

}
