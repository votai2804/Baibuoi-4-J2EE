package com.example.phattrienungdungvoij2ee_bai4.model;

public enum CategoryEnum {
    ELECTRONICS(1, "Điện tử"),
    CLOTHES(2, "Quần áo"),
    BOOKS(3, "Sách"),
    FURNITURE(4, "Nội thất"),
    FOOD(5, "Thực phẩm");
    
    private final int id;
    private final String name;
    
    CategoryEnum(int id, String name) {
        this.id = id;
        this.name = name;
    }
    
    public int getId() {
        return id;
    }
    
    public String getName() {
        return name;
    }
    
    public static CategoryEnum getById(int id) {
        for (CategoryEnum cat : CategoryEnum.values()) {
            if (cat.id == id) {
                return cat;
            }
        }
        return null;
    }
    
    public static Category toCategoryModel(int id) {
        CategoryEnum catEnum = getById(id);
        if (catEnum != null) {
            Category category = new Category();
            category.setId(catEnum.id);
            category.setName(catEnum.name);
            return category;
        }
        return null;
    }
}
