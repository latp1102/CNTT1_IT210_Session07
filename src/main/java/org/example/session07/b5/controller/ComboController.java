package org.example.session07.b5.controller;

import org.example.session07.b5.model.Combo;
import org.example.session07.b5.model.ComboStorage;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/combo")
public class ComboController {
    @GetMapping("/create")
    public String form(Model model) {
        model.addAttribute("combo", new Combo());
        return "b5/combo-form";
    }
    @PostMapping("/save")
    public String save(@ModelAttribute Combo combo, @RequestParam("banner") MultipartFile file, Model model) throws Exception {
        if (combo.getItemList() == null || combo.getItemList().size() < 2) {
            model.addAttribute("error", "Combo phải có ít nhất 2 món");
            return "b5/combo-form";
        }
        combo.setBanner(file.getOriginalFilename());
        ComboStorage.combos.add(combo);
        String json = "{ \"name\": \"" + combo.getName() + "\" }";

        System.out.println("COMBO JSON:");
        System.out.println(json);
        model.addAttribute("message", "Tạo combo thành công");
        return "b5/combo-form";
    }
}