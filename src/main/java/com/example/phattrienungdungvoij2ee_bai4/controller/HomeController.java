package com.example.phattrienungdungvoij2ee_bai4.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("title", "Trang chủ");
        return "redirect:/products";
    }

    @GetMapping("/403")
    public String accessDenied(Model model) {
        model.addAttribute("title", "Lỗi truy cập");
        return "error/403";
    }
}
