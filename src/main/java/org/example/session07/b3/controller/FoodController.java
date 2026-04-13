package org.example.session07.b3.controller;

import org.example.session07.b3.model.Food;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/foods")
public class FoodController {
    private static final List<Food> foods = new ArrayList<>();
    @ModelAttribute("categories")
    public List<String> categories() {
        return List.of("Món chính", "Món phụ", "Món ăn");
    }
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("food", new Food());
        return "b3/add-food";
    }
    @PostMapping("/add")
    public String addFood(@ModelAttribute Food food, @RequestParam("image") MultipartFile file, Model model) {
        if (file.isEmpty()) {
            model.addAttribute("error", "Vui lòng chọn hình ảnh!");
            return "b3/add-food";
        }
        String contentType = file.getContentType();
        if (contentType == null || !contentType.startsWith("image/")) {
            model.addAttribute("error", "Chỉ chấp nhận file hình ảnh!");
            return "b3/add-food";
        }
        if (food.getPrice() < 0) {
            model.addAttribute("error", "Giá tiền phải >= 0");
            return "b3/add-food";
        }
        // lưu file vào server
        String uploadDir = "C:/RikkeiFood_Temp/";
        File dir = new File(uploadDir);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
        try {
            file.transferTo(new File(uploadDir + fileName));
        } catch (IOException e) {
            model.addAttribute("error", "Upload file thất bại!");
            return "b3/add-food";
        }
        // lưu đường dẫn ảnh
        food.setImage(uploadDir + fileName);
        foods.add(food);
        System.out.println("=== MÓN MỚI ===");
        System.out.println("Tên: " + food.getName());
        System.out.println("Danh mục: " + food.getCategory());
        System.out.println("Giá: " + food.getPrice());
        System.out.println("Ảnh: " + food.getImage());
        System.out.println("Tổng số món: " + foods.size());
        return "redirect:/foods/add";
    }
}
