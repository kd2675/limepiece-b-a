package com.example.api.limepiece.rep.jpa.feed;

import com.example.api.auth.rep.jpa.user.UserEntity;
import com.example.api.auth.rep.common.CommonUserEntity;
import com.example.api.limepiece.rep.jpa.category.CategoryEntity;
import com.example.api.limepiece.rep.jpa.categoryfeed.CategoryFeedEntity;
import com.example.api.limepiece.rep.jpa.feedcomment.FeedCommentEntity;
import com.example.api.limepiece.rep.jpa.feedlike.FeedLikeEntity;
import com.example.api.limepiece.rep.jpa.feedpicture.FeedPictureEntity;
import com.example.api.limepiece.rep.jpa.feedvisit.FeedVisitEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "LIMEPIECE_FEED_TB")
public class FeedEntity extends CommonUserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "feed_id")
    private Long feedId;

    @Column(name = "feed_title", length = 60, nullable = false)
    private String feedTitle;

    @Column(name = "feed_content", columnDefinition = "TEXT", nullable = false)
    private String feedContent;

    @Column(name = "feed_short", columnDefinition = "TEXT", nullable = false)
    private String feedShort;


    @ManyToOne
    @JoinColumn(name = "id", nullable = false)
    private UserEntity userEntity;

    @Builder.Default
    @OneToMany(mappedBy = "feedEntity", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CategoryFeedEntity> categoryFeedEntity = new ArrayList<>();

    public void addCategoryFeedEntity(final CategoryFeedEntity categoryFeedEntity) {
        this.categoryFeedEntity.add(categoryFeedEntity);
        categoryFeedEntity.updFeedEntity(this);
    }

    @Builder.Default
    @OneToMany(mappedBy = "feedEntity", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<FeedPictureEntity> feedPictureEntityList = new ArrayList<>();

    public void addFeedPictureEntity(final FeedPictureEntity feedPictureEntity) {
        this.feedPictureEntityList.add(feedPictureEntity);
        feedPictureEntity.updFeedEntity(this);
    }

    @Builder.Default
    @OneToMany(mappedBy = "feedEntity", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<FeedCommentEntity> feedCommentEntityList = new ArrayList<>();

    @Builder.Default
    @OneToMany(mappedBy = "feedEntity", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<FeedLikeEntity> feedLikeEntityList = new ArrayList<>();

    public void updFeedEntity(String feedTitle, String feedContent, String feedShort, List<String> categoryFeedEntityList, List<String> feedPictureEntityList) {
        this.feedTitle = feedTitle;
        this.feedContent = feedContent;
        this.feedShort = feedShort;
        feedLikeEntityList.clear();
        Optional.ofNullable(categoryFeedEntityList).orElseGet(ArrayList::new).stream()
                .forEach(s -> {
                    this.addCategoryFeedEntity(CategoryFeedEntity.builder()
                            .feedEntity(this)
                            .categoryEntity(CategoryEntity.builder().categoryId(Long.valueOf(s)).build())
                            .build());
                });
        Optional.ofNullable(feedPictureEntityList).orElseGet(ArrayList::new).stream()
                .forEach(s -> {
                    this.addFeedPictureEntity(FeedPictureEntity.builder()
                            .feedPictureContent(s)
                            .feedEntity(this)
                            .build());
                });
    }

    @Builder.Default
    @OneToMany(mappedBy = "feedEntity", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<FeedVisitEntity> feedVisit = new ArrayList<>();


}
