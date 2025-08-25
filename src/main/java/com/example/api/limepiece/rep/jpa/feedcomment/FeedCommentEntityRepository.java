package com.example.api.limepiece.rep.jpa.feedcomment;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FeedCommentEntityRepository extends JpaRepository<FeedCommentEntity, Long> {
    Long countByFeedEntity_FeedId(Long feedId);

    List<FeedCommentEntity> findByFeedEntity_FeedId(Long feedId, Pageable pageable);
}