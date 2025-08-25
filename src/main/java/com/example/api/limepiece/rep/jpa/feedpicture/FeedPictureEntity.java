package com.example.api.limepiece.rep.jpa.feedpicture;

import com.example.api.limepiece.rep.jpa.feed.FeedEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "LIMEPIECE_FEED_PICTURE_TB")
public class FeedPictureEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "feed_picture_id")
    private Long feedPictureId;

    @Column(name = "feed_picture_content", nullable = false, length = 300)
    private String feedPictureContent;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "feed_id", nullable = false)
    private FeedEntity feedEntity;

    public void updFeedEntity(FeedEntity feedEntity) {
        this.feedEntity = feedEntity;
    }

}