package com.example.api.limepiece.rep.jpa.categoryfeed;

import lombok.Data;

@Data
public class CategoryFeedDTO {
    private Long categoryFeedId;
    private Long feedId;
    private Long categoryId;
    private String categoryContent;
    public CategoryFeedDTO(CategoryFeedEntity categoryFeedEntity) {
        this.categoryFeedId = categoryFeedEntity.getCategoryFeedId();
        this.feedId = categoryFeedEntity.getFeedEntity().getFeedId();
        this.categoryId = categoryFeedEntity.getCategoryEntity().getCategoryId();
        this.categoryContent = categoryFeedEntity.getCategoryEntity().getCategoryContent();
    }
}
