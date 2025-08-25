package com.example.api.limepiece.rep.jpa.feedcomment;

import com.example.api.auth.rep.jpa.user.UserEntity;
import com.example.api.auth.rep.common.CommonDateEntity;
import com.example.api.limepiece.rep.jpa.feed.FeedEntity;
import com.example.api.limepiece.rep.jpa.feedcommentlike.FeedCommentLikeEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "LIMEPIECE_FEED_COMMENT_TB")
public class FeedCommentEntity extends CommonDateEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "feed_comment_id", nullable = false)
    private Long feedCommentId;

    @Column(name = "feed_comment_content", length = 60, nullable = false)
    private String feedCommentContent;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "feed_id", nullable = false)
    private FeedEntity feedEntity;

    @ManyToOne
    @JoinColumn(name = "id", nullable = false)
    private UserEntity userEntity;

    @Builder.Default
    @OneToMany(mappedBy = "feedCommentEntity", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<FeedCommentLikeEntity> feedCommentLikeEntityList = new ArrayList<>();

}