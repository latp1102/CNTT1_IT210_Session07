package org.example.session07.b1.controller;

import org.example.session07.b1.model.RestaurantProfile;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class profile {
    @GetMapping("/profile")
    public String profile(Model model) {
        model.addAttribute("RestaurantName", new RestaurantProfile());
        return "b1/profile";
    }
}