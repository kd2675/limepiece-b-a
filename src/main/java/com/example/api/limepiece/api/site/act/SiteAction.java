package com.example.api.limepiece.api.site.act;

import com.example.api.common.base.dto.DataResponseDTO;
import com.example.api.limepiece.api.site.biz.SiteService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(value = {"/api/limepiece/site"})
public class SiteAction {
    private final SiteService siteService;
    @GetMapping("/visit/cnt")
    public DataResponseDTO<Long> siteVisitCnt() {
        return DataResponseDTO.of(siteService.siteVisitCnt());
    }

    @PostMapping("/visit/ins")
    public void insSiteVisit() {
        siteService.ins();
    }
}
