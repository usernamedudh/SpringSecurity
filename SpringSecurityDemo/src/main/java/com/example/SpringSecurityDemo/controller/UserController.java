package com.example.SpringSecurityDemo.controller;

import com.example.SpringSecurityDemo.model.User;
import com.example.SpringSecurityDemo.repository.UserRepository;
import com.example.SpringSecurityDemo.service.CustomUserDetailsService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class UserController {

    private final CustomUserDetailsService userService;
    private final UserRepository userRepository;

    public UserController(CustomUserDetailsService userService, UserRepository userRepository) {
        this.userService = userService;
        this.userRepository = userRepository;
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String register(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute("user") User user) {
        userService.save(user);
        return "redirect:/login";
    }

    @GetMapping("/users")
    public String usersList(Model model) {
        model.addAttribute("users", userRepository.findAll());
        return "users";
    }
}
