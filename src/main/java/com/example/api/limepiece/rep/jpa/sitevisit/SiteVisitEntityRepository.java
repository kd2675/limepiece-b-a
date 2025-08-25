package com.example.api.limepiece.rep.jpa.sitevisit;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;

public interface SiteVisitEntityRepository extends JpaRepository<SiteVisitEntity, Long> {
    @Query("select count(distinct i.siteVisitIp) from SiteVisitEntity i where i.createDate between :sDate and :eDate")
    Long countDistinctSiteVisitIp(@Param("sDate") LocalDateTime sDate, @Param("eDate") LocalDateTime eDate);
}