package com.example.api.limepiece.rep.jpa.feedvisit;

import com.example.api.auth.rep.common.CommonDateEntity;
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
@Table(name = "LIMEPIECE_FEED_VISIT_TB")
public class FeedVisitEntity extends CommonDateEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "feed_visit_id")
    private Long feedVisitId;

    @Column(name = "feed_visit_ip", nullable = false, length = 60)
    private String feedVisitIp;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "feed_id", nullable = false)
    private FeedEntity feedEntity;

}
