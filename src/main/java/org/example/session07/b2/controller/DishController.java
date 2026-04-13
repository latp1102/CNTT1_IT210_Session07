package org.example.session07.b2.controller;

import org.example.session07.b2.model.Dish;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/merchant/dish")
public class DishController {
    @ModelAttribute("categories")
    public List<String> categories() {
        return Arrays.asList("Món chính", "Món phụ", "Món ăn");
    }
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("dish", new Dish());
        return "b2/add-dish";
    }
    @GetMapping("/edit")
    public String showEditForm(Model model) {
        model.addAttribute("dish", new Dish("Trà", "Đồ uống"));
        return "b2/edit-dish";
    }
    @GetMapping
    public String showSearchPage(Model model) {
        return "b2/search-dish";
    }
}
