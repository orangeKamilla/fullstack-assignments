package com.packt.courseplatform.web;

import com.packt.courseplatform.domain.AppUser;
import com.packt.courseplatform.domain.AppUserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/register")
public class RegisterController {

    private final AppUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public RegisterController(AppUserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping
    public ResponseEntity<?> register(@RequestBody AppUser newUser) {
        if (userRepository.findByUsername(newUser.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body("Username already exists");
        }

        newUser.setPassword(passwordEncoder.encode(newUser.getPassword()));

        if (newUser.getRole() == null || newUser.getRole().isBlank()) {
            newUser.setRole("USER");
        }

        userRepository.save(newUser);

        return ResponseEntity.ok("User registered successfully");
    }
}
