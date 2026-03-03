package com.example.phattrienungdungvoij2ee_bai4.service;

import com.example.phattrienungdungvoij2ee_bai4.model.Category;
import java.util.List;

public interface CategoryService {

    // Lấy tất cả danh mục
    List<Category> getAllCategories();

    // Lấy danh mục theo id
    Category getCategoryById(Long id);

    // Thêm danh mục mới
    Category createCategory(Category category);

    // Cập nhật danh mục
    Category updateCategory(Long id, Category category);

    // Xóa danh mục
    void deleteCategory(Long id);
}
