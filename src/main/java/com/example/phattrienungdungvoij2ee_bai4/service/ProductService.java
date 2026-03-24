package com.example.phattrienungdungvoij2ee_bai4.service;

import com.example.phattrienungdungvoij2ee_bai4.model.Product;
import java.util.List;

import org.springframework.data.domain.Page;

public interface ProductService {

    // Lấy tất cả sản phẩm
    List<Product> getAllProducts();

    // Phân trang sản phẩm
    Page<Product> getProductsPaginated(int page, int size, String sortField, String sortDir);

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

    // Tìm sản phẩm theo tên có phân trang
    Page<Product> getProductsByNamePaginated(String name, int page, int size, String sortField, String sortDir);

    // Lấy sản phẩm theo danh mục
    List<Product> getProductsByCategory(Long categoryId);
    
    // Lấy sản phẩm theo danh mục có phân trang
    Page<Product> getProductsByCategoryPaginated(Long categoryId, int page, int size, String sortField, String sortDir);
}
