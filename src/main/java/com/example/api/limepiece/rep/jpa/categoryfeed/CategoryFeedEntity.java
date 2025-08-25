package com.example.api.limepiece.rep.jpa.categoryfeed;

import com.example.api.limepiece.rep.jpa.category.CategoryEntity;
import com.example.api.limepiece.rep.jpa.feed.FeedEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Getter
@Builder
@Entity
@Table(name = "LIMEPIECE_CATEGORY_FEED_TB")
@NoArgsConstructor
@AllArgsConstructor
public class CategoryFeedEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "category_feed_id")
    private Long categoryFeedId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "feed_id", nullable = false)
    private FeedEntity feedEntity;

    public void updFeedEntity(FeedEntity feedEntity) {
        this.feedEntity = feedEntity;
    }

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private CategoryEntity categoryEntity;

    public void updCategoryEntity(CategoryEntity categoryEntity) {
        this.categoryEntity = categoryEntity;
    }
}
