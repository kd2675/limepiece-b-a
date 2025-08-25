package com.example.api.limepiece.rep.jpa.category;

import com.example.api.limepiece.rep.jpa.categoryfeed.CategoryFeedEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Getter
@Builder
@Entity
@Table(name = "LIMEPIECE_CATEGORY_TB")
@NoArgsConstructor
@AllArgsConstructor
public class CategoryEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "category_id")
    private Long categoryId;

    @Column(name = "category_content", nullable = false, length = 30)
    private String categoryContent;

    @Column(name = "category_login", columnDefinition = "char", nullable = false, length = 1)
    private String categoryLogin;

    @Builder.Default
//    @OneToMany(mappedBy = "feedEntity", cascade = CascadeType.ALL)
    @OneToMany(mappedBy = "feedEntity")
    private List<CategoryFeedEntity> categoryFeedEntity = new ArrayList<>();

    public void addCategoryFeed(final CategoryFeedEntity categoryFeedEntity) {
        this.categoryFeedEntity.add(categoryFeedEntity);
        categoryFeedEntity.updCategoryEntity(this);
    }
}
