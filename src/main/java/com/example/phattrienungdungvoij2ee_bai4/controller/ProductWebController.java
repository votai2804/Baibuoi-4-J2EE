package com.example.phattrienungdungvoij2ee_bai4.controller;

import com.example.phattrienungdungvoij2ee_bai4.model.Category;
import com.example.phattrienungdungvoij2ee_bai4.model.Product;
import com.example.phattrienungdungvoij2ee_bai4.service.CategoryService;
import com.example.phattrienungdungvoij2ee_bai4.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;
import java.util.List;

@Controller
@RequestMapping("/products")
public class ProductWebController {

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryService categoryService;

    /**
     * Hiển thị danh sách sản phẩm
     */
    @GetMapping
    public String listProducts(
            @RequestParam(required = false) String name,
            Model model) {
        List<Product> products;

        if (name != null && !name.isEmpty()) {
            products = productService.getProductsByName(name);
        } else {
            products = productService.getAllProducts();
        }

        model.addAttribute("products", products);
        model.addAttribute("title", "Danh sách sản phẩm");
        return "product/products";
    }

    /**
     * Trang tạo sản phẩm
     */
    @GetMapping("/create")
    @PreAuthorize("hasRole('ADMIN')")
    public String showCreateForm(Model model) {
        Product product = new Product();
        model.addAttribute("product", product);
        model.addAttribute("title", "Thêm sản phẩm");
        model.addAttribute("categories", categoryService.getAllCategories());
        return "product/create";
    }

    /**
     * Tạo sản phẩm mới
     */
    @PostMapping("/create")
    @PreAuthorize("hasRole('ADMIN')")
    public String createProduct(@Valid @ModelAttribute("product") Product product,
            BindingResult result,
            @RequestParam(name = "categoryId", defaultValue = "0") Long categoryId,
            Model model) {
        try {
            if (result.hasErrors()) {
                model.addAttribute("categories", categoryService.getAllCategories());
                model.addAttribute("product", product);
                return "product/create";
            }

            // Thiết lập danh mục nếu được chọn
            if (categoryId > 0) {
                Category category = categoryService.getCategoryById(categoryId);
                if (category != null) {
                    product.setCategory(category);
                }
            }

            productService.createProduct(product);
            return "redirect:/products?success=true";
        } catch (Exception e) {
            model.addAttribute("categories", categoryService.getAllCategories());
            model.addAttribute("product", product);
            model.addAttribute("error", "Lỗi: " + e.getMessage());
            return "product/create";
        }
    }

    /**
     * Trang chỉnh sửa sản phẩm
     */
    @GetMapping("/{id}/edit")
    @PreAuthorize("hasRole('ADMIN')")
    public String showEditForm(@PathVariable Long id, Model model) {
        Product product = productService.getProductById(id);
        if (product == null) {
            return "redirect:/products?error=not_found";
        }

        model.addAttribute("product", product);
        model.addAttribute("title", "Cập nhật sản phẩm");
        model.addAttribute("categories", categoryService.getAllCategories());

        return "product/create";
    }

    /**
     * Cập nhật sản phẩm
     */
    @PostMapping("/{id}/update")
    @PreAuthorize("hasRole('ADMIN')")
    public String updateProduct(@PathVariable Long id,
            @Valid @ModelAttribute("product") Product product,
            BindingResult result,
            @RequestParam(name = "categoryId", defaultValue = "0") Long categoryId,
            Model model) {
        try {
            if (result.hasErrors()) {
                model.addAttribute("product", productService.getProductById(id));
                model.addAttribute("categories", categoryService.getAllCategories());
                return "product/create";
            }

            // Thiết lập danh mục nếu được chọn
            if (categoryId > 0) {
                Category category = categoryService.getCategoryById(categoryId);
                if (category != null) {
                    product.setCategory(category);
                }
            }

            productService.updateProduct(id, product);
            return "redirect:/products?success=true";
        } catch (Exception e) {
            model.addAttribute("product", productService.getProductById(id));
            model.addAttribute("categories", categoryService.getAllCategories());
            model.addAttribute("error", "Lỗi: " + e.getMessage());
            return "product/create";
        }
    }

    /**
     * Xóa sản phẩm
     */
    @GetMapping("/{id}/delete")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteProduct(@PathVariable Long id) {
        Product product = productService.getProductById(id);
        if (product != null) {
            productService.deleteProduct(id);
            return "redirect:/products?success=true";
        }
        return "redirect:/products?error=not_found";
    }

    /**
     * Tìm kiếm sản phẩm
     */
    @GetMapping("/search")
    public String searchProducts(@RequestParam String name, Model model) {
        List<Product> products = productService.getProductsByName(name);
        model.addAttribute("products", products);
        model.addAttribute("searchKeyword", name);
        model.addAttribute("title", "Tìm kiếm: " + name);
        return "product/products";
    }
}
