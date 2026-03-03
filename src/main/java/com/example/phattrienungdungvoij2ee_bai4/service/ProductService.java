package com.example.phattrienungdungvoij2ee_bai4.service;

import com.example.phattrienungdungvoij2ee_bai4.model.Product;
import java.util.List;

public interface ProductService {

    // Lấy tất cả sản phẩm
    List<Product> getAllProducts();

    // Lấy sản phẩm theo id
    Product getProductById(Long id);

    // Thêm sản phẩm mới
    Product createProduct(Product product);

    // Cập nhật sản phẩm
    Product updateProduct(Long id, Product product);

    // Xóa sản phẩm
    void deleteProduct(Long id);

    // Tìm sản phẩm theo tên
    List<Product> getProductsByName(String name);

    // Lấy sản phẩm theo danh mục
    List<Product> getProductsByCategory(Long categoryId);
}
