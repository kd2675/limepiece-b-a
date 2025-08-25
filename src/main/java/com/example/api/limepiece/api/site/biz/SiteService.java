package com.example.api.limepiece.api.site.biz;

import com.example.api.common.utils.DateUtils;
import com.example.api.common.utils.RequestUtils;
import com.example.api.limepiece.rep.jpa.sitevisit.SiteVisitEntity;
import com.example.api.limepiece.rep.jpa.sitevisit.SiteVisitEntityRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class SiteService {
    private final SiteVisitEntityRepository siteVisitEntityRepository;

    public long siteVisitCnt() {
        List<LocalDateTime> monthDateList = DateUtils.getMonthDateList(LocalDateTime.now());
        return siteVisitEntityRepository.countDistinctSiteVisitIp(
                Optional.ofNullable(monthDateList.get(0)).orElseGet(LocalDateTime::now),
                Optional.ofNullable(monthDateList.get(1)).orElseGet(LocalDateTime::now)
        );
    }

    public void ins() {
        SiteVisitEntity siteVisitEntity = SiteVisitEntity.builder().siteVisitIp(RequestUtils.getClientIP()).build();
        siteVisitEntityRepository.save(siteVisitEntity);
    }
}
