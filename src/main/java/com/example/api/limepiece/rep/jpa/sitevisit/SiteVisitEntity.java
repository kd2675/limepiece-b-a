package com.example.api.limepiece.rep.jpa.sitevisit;

import com.example.api.auth.rep.common.CommonDateEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "LIMEPIECE_SITE_VISIT_TB")
public class SiteVisitEntity extends CommonDateEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "site_visit_id", nullable = false)
    private Long siteVisitId;

    @Column(name = "site_visit_ip", nullable = false, length = 60)
    private String siteVisitIp;

}