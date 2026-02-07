package com.example.phattrienungdungvoij2ee_bai4.service;

import com.example.phattrienungdungvoij2ee_bai4.model.Category;
import com.example.phattrienungdungvoij2ee_bai4.model.CategoryEnum;
import com.example.phattrienungdungvoij2ee_bai4.model.Product;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {
    
    // Danh sách sản phẩm (thay thế cho database)
    private List<Product> products = new ArrayList<>();
    private int nextId = 1;
    
    public ProductServiceImpl() {
        // Khởi tạo dữ liệu mẫu
        initializeSampleData();
    }
    
    private void initializeSampleData() {
        // Thêm sản phẩm mẫu
        Product p1 = new Product();
        p1.setId(nextId++);
        p1.setName("Laptop Dell XPS 13");
        p1.setImage("https://via.placeholder.com/200?text=Laptop");
        p1.setPrice(25000000);
        p1.setCategory(CategoryEnum.toCategoryModel(CategoryEnum.ELECTRONICS.getId()));
        products.add(p1);
        
        Product p2 = new Product();
        p2.setId(nextId++);
        p2.setName("iPhone 15 Pro");
        p2.setImage("https://via.placeholder.com/200?text=iPhone");
        p2.setPrice(30000000);
        p2.setCategory(CategoryEnum.toCategoryModel(CategoryEnum.ELECTRONICS.getId()));
        products.add(p2);
        
        Product p3 = new Product();
        p3.setId(nextId++);
        p3.setName("Áo thun Cotton cao cấp");
        p3.setImage("https://via.placeholder.com/200?text=Tshirt");
        p3.setPrice(150000);
        p3.setCategory(CategoryEnum.toCategoryModel(CategoryEnum.CLOTHES.getId()));
        products.add(p3);
        
        Product p4 = new Product();
        p4.setId(nextId++);
        p4.setName("Clean Code - Robert Martin");
        p4.setImage("https://via.placeholder.com/200?text=Book");
        p4.setPrice(350000);
        p4.setCategory(CategoryEnum.toCategoryModel(CategoryEnum.BOOKS.getId()));
        products.add(p4);
    }
    
    @Override
    public List<Product> getAllProducts() {
        return new ArrayList<>(products);
    }
    
    @Override
    public Product getProductById(int id) {
        return products.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }
    
    @Override
    public Product createProduct(Product product) {
        product.setId(nextId++);
        products.add(product);
        return product;
    }
    
    @Override
    public Product updateProduct(int id, Product product) {
        Product existingProduct = getProductById(id);
        if (existingProduct != null) {
            existingProduct.setName(product.getName());
            existingProduct.setImage(product.getImage());
            existingProduct.setPrice(product.getPrice());
            existingProduct.setCategory(product.getCategory());
            return existingProduct;
        }
        return null;
    }
    
    @Override
    public void deleteProduct(int id) {
        products.removeIf(p -> p.getId() == id);
    }
    
    @Override
    public List<Product> getProductsByName(String name) {
        return products.stream()
                .filter(p -> p.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Product> getProductsByCategory(int categoryId) {
        return products.stream()
                .filter(p -> p.getCategory() != null && p.getCategory().getId() == categoryId)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Category> getAllCategories() {
        List<Category> categories = new ArrayList<>();
        for (CategoryEnum catEnum : CategoryEnum.values()) {
            Category cat = new Category();
            cat.setId(catEnum.getId());
            cat.setName(catEnum.getName());
            categories.add(cat);
        }
        return categories;
    }
}
