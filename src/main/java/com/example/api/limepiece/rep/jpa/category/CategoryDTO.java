package com.example.api.limepiece.rep.jpa.category;

import lombok.Data;

@Data
public class CategoryDTO {
    private Long categoryId;
    private String categoryContent;
    private String categoryLogin;
    public CategoryDTO(CategoryEntity categoryEntity) {
        this.categoryId = categoryEntity.getCategoryId();
        this.categoryContent = categoryEntity.getCategoryContent();
        this.categoryLogin = categoryEntity.getCategoryLogin();
    }
}
