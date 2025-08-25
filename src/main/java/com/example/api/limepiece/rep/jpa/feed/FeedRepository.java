package com.example.api.limepiece.rep.jpa.feed;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FeedRepository extends JpaRepository<FeedEntity, Long> {
//    List<FeedEntity> findByFeedCategory_FeedCategoryId(Long feedCategory, Pageable pageable);

    List<FeedEntity> findByCategoryFeedEntity_CategoryFeedId(Long categoryFeedId, Pageable pageable);
}
