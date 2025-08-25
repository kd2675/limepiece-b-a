package com.example.api.limepiece.rep.jpa.feedlike;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FeedLikeEntityRepository extends JpaRepository<FeedLikeEntity, Long> {
    Optional<FeedLikeEntity> findByUserEntity_IdAndFeedEntity_FeedId(Long Id, Long feedId);

    Long countByFeedEntity_FeedId(Long feedId);

    Long countByFeedEntity_FeedIdAndUserEntity_Id(Long feedId, Long Id);

}