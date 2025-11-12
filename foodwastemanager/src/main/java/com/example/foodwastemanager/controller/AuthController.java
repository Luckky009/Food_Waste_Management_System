package com.example.foodwastemanager.controller;

import com.example.foodwastemanager.model.User;
import com.example.foodwastemanager.repository.UserRepository;
import com.example.foodwastemanager.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    private final UserRepository userRepository;
    private final UserService userService;

    public AuthController(UserRepository userRepository){
        this.userRepository = userRepository;
        this.userService = new UserService(userRepository);
    }

    @GetMapping("/register")
    public String registerForm(Model model){
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String registerSubmit(@ModelAttribute User user, Model model){
        if(userRepository.findByEmail(user.getEmail()).isPresent()){
            model.addAttribute("error","Email already in use");
            return "register";
        }
        userService.registerUser(user);
        return "redirect:/login";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model){
        // simple routing based on logged-in user not implemented in this scaffold;
        // developers should add logic to redirect to appropriate donor/ngo/admin dashboard
        return "dashboard"; 
    }
}
