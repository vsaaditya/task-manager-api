package com.adi.todolist;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    JwtUtil jwtUtil;

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {
        // hardcoded credentials for now
        if (request.getUsername().equals("Adi") &&
                request.getPassword().equals("1234")) {
            return jwtUtil.generateToken(request.getUsername());
        }
        return "Invalid credentials!";
    }
}
