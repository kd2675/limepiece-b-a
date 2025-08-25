package com.example.api.limepiece.rep.jpa.feedpicture;

import org.springframework.data.jpa.repository.JpaRepository;

public interface FeedPictureRepository extends JpaRepository<FeedPictureEntity, Long> {
    void deleteByFeedEntity_FeedId(long feedId);

}