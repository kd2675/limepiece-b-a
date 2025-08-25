package com.example.api.limepiece.rep.jpa.feedcommentlike;

import com.example.api.auth.rep.jpa.user.UserEntity;
import com.example.api.limepiece.rep.jpa.feedcomment.FeedCommentEntity;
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
@Table(name = "LIMEPIECE_FEED_COMMENT_LIKE_TB")
public class FeedCommentLikeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "feed_comment_like_id", nullable = false)
    private Long feedCommentLikeId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "feed_comment_id", nullable = false)
    private FeedCommentEntity feedCommentEntity;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id", nullable = false)
    private UserEntity userEntity;

}