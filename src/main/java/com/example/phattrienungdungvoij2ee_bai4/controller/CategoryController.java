package com.example.phattrienungdungvoij2ee_bai4.controller;

import com.example.phattrienungdungvoij2ee_bai4.model.Category;
import com.example.phattrienungdungvoij2ee_bai4.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;

@Controller
@RequestMapping("/categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    /**
     * Hiển thị danh sách danh mục
     */
    @GetMapping
    public String listCategories(Model model) {
        model.addAttribute("categories", categoryService.getAllCategories());
        model.addAttribute("title", "Danh sách danh mục");
        return "category/categories";
    }

    /**
     * Trang tạo danh mục
     */
    @GetMapping("/create")
    @PreAuthorize("hasRole('ADMIN')")
    public String showCreateForm(Model model) {
        model.addAttribute("category", new Category());
        model.addAttribute("title", "Thêm danh mục");
        return "category/category_form";
    }

    /**
     * Tạo danh mục mới
     */
    @PostMapping("/create")
    @PreAuthorize("hasRole('ADMIN')")
    public String createCategory(@Valid @ModelAttribute("category") Category category,
            BindingResult result,
            Model model) {
        if (result.hasErrors()) {
            model.addAttribute("title", "Thêm danh mục");
            return "category/category_form";
        }
        categoryService.createCategory(category);
        return "redirect:/categories?success=true";
    }

    /**
     * Trang chỉnh sửa danh mục
     */
    @GetMapping("/{id}/edit")
    @PreAuthorize("hasRole('ADMIN')")
    public String showEditForm(@PathVariable Long id, Model model) {
        Category category = categoryService.getCategoryById(id);
        if (category == null) {
            return "redirect:/categories?error=not_found";
        }
        model.addAttribute("category", category);
        model.addAttribute("title", "Cập nhật danh mục");
        return "category/category_form";
    }

    /**
     * Cập nhật danh mục
     */
    @PostMapping("/{id}/update")
    @PreAuthorize("hasRole('ADMIN')")
    public String updateCategory(@PathVariable Long id,
            @Valid @ModelAttribute("category") Category category,
            BindingResult result,
            Model model) {
        if (result.hasErrors()) {
            model.addAttribute("title", "Cập nhật danh mục");
            return "category/category_form";
        }
        categoryService.updateCategory(id, category);
        return "redirect:/categories?success=true";
    }

    /**
     * Xóa danh mục
     */
    @GetMapping("/{id}/delete")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteCategory(@PathVariable Long id) {
        Category category = categoryService.getCategoryById(id);
        if (category != null) {
            categoryService.deleteCategory(id);
            return "redirect:/categories?success=true";
        }
        return "redirect:/categories?error=not_found";
    }
}
