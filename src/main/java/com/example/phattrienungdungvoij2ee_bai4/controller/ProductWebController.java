package com.example.phattrienungdungvoij2ee_bai4.controller;

import com.example.phattrienungdungvoij2ee_bai4.model.Category;
import com.example.phattrienungdungvoij2ee_bai4.model.CategoryEnum;
import com.example.phattrienungdungvoij2ee_bai4.model.Product;
import com.example.phattrienungdungvoij2ee_bai4.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/products")
public class ProductWebController {
    
    @Autowired
    private ProductService productService;
    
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
    public String showCreateForm(Model model) {
        Product product = new Product();
        model.addAttribute("product", product);
        model.addAttribute("title", "Thêm sản phẩm");
        model.addAttribute("categories", productService.getAllCategories());
        return "product/create";
    }
    
    /**
     * Tạo sản phẩm mới
     */
    @PostMapping("/create")
    public String createProduct(@Valid @ModelAttribute("product") Product product, 
                               BindingResult result,
                               @RequestParam(name = "categoryId", defaultValue = "0") int categoryId,
                               Model model) {
        try {
            if (result.hasErrors()) {
                model.addAttribute("categories", productService.getAllCategories());
                model.addAttribute("product", product);
                return "product/create";
            }
            
            // Thiết lập danh mục nếu được chọn
            if (categoryId > 0) {
                Category category = CategoryEnum.toCategoryModel(categoryId);
                if (category != null) {
                    product.setCategory(category);
                }
            }
            
            productService.createProduct(product);
            return "redirect:/products?success=true";
        } catch (Exception e) {
            model.addAttribute("categories", productService.getAllCategories());
            model.addAttribute("product", product);
            model.addAttribute("error", "Lỗi: " + e.getMessage());
            return "product/create";
        }
    }
    
    /**
     * Trang chỉnh sửa sản phẩm
     */
    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable int id, Model model) {
        Product product = productService.getProductById(id);
        if (product == null) {
            return "redirect:/products?error=not_found";
        }
        
        model.addAttribute("product", product);
        model.addAttribute("title", "Cập nhật sản phẩm");
        model.addAttribute("categories", productService.getAllCategories());
        
        return "product/create";
    }
    
    /**
     * Cập nhật sản phẩm
     */
    @PostMapping("/{id}/update")
    public String updateProduct(@PathVariable int id, 
                               @Valid @ModelAttribute("product") Product product, 
                               BindingResult result,
                               @RequestParam(name = "categoryId", defaultValue = "0") int categoryId,
                               Model model) {
        try {
            if (result.hasErrors()) {
                model.addAttribute("product", productService.getProductById(id));
                model.addAttribute("categories", productService.getAllCategories());
                return "product/create";
            }
            
            // Thiết lập danh mục nếu được chọn
            if (categoryId > 0) {
                Category category = CategoryEnum.toCategoryModel(categoryId);
                if (category != null) {
                    product.setCategory(category);
                }
            }
            
            productService.updateProduct(id, product);
            return "redirect:/products?success=true";
        } catch (Exception e) {
            model.addAttribute("product", productService.getProductById(id));
            model.addAttribute("categories", productService.getAllCategories());
            model.addAttribute("error", "Lỗi: " + e.getMessage());
            return "product/create";
        }
    }
    
    /**
     * Xóa sản phẩm
     */
    @GetMapping("/{id}/delete")
    public String deleteProduct(@PathVariable int id) {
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
