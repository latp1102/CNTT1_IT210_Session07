package org.example.session07.b4.controller;

import org.example.session07.b4.Model.Food;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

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
    public String addFood(
            @ModelAttribute Food food,
            @RequestParam("image") MultipartFile file,
            RedirectAttributes redirectAttributes,
            Model model) {
        if (file == null || file.isEmpty()) {
            model.addAttribute("error", "Vui lòng chọn hình ảnh");
            return "b3/add-food";
        }
        String type = file.getContentType();
        if (type == null || !type.startsWith("image/")) {
            model.addAttribute("error", "File phải là hình ảnh");
            return "b3/add-food";
        }
        if (file.getSize() > 2 * 1024 * 1024) {
            model.addAttribute("error", "Hình ảnh > 2MB");
            return "b3/add-food";
        }
        if (food.getPrice() < 0) {
            model.addAttribute("error", "Giá không hợp lệ");
            return "b3/add-food";
        }
        String uploadDir = "C:/RikkeiFood_Temp/";
        File dir = new File(uploadDir);
        if (!dir.exists()) dir.mkdirs();
        String originalName = file.getOriginalFilename();
        if(originalName == null || !originalName.contains(".")){
            model.addAttribute("error","Tên file không hợp lệ");
            return "b3/add-food";
        }
        String ext = originalName.substring(originalName.lastIndexOf("."));
        String newName = UUID.randomUUID() + ext;
        try {
            file.transferTo(new File(uploadDir + newName));
        } catch (Exception e) {
            model.addAttribute("error", "Upload thất bại");
            return "b3/add-food";
        }
        food.setImage(uploadDir + newName);
        foods.add(food);
        int id = foods.size();
        redirectAttributes.addFlashAttribute(
                "message",
                "Thêm món ăn thành công");
        return "redirect:/foods/detail/" + id;
    }
    @GetMapping("/detail/{id}")
    public String showDetail(@PathVariable int id, Model model){
        if(id <= 0 || id > foods.size()){
            return "redirect:/foods/add";
        }
        model.addAttribute("food", foods.get(id-1));
        return "b4/food-detail";
    }
}