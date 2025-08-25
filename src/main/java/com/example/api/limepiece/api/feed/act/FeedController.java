package com.example.api.limepiece.api.feed.act;

import com.example.api.common.base.dto.DataResponseDTO;
import com.example.api.auth.rep.jpa.user.UserEntity;
import com.example.api.limepiece.api.feed.biz.FeedService;
import com.example.api.limepiece.api.feed.dto.*;
import com.example.api.limepiece.rep.jpa.feed.FeedDTO;
import com.example.api.limepiece.rep.jpa.feedcomment.FeedCommentDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(value = {"/api/limepiece/feed"})
public class FeedController {

    private final FeedService feedService;

    @GetMapping("/selFeedList/{id}")
    public DataResponseDTO<List<FeedDTO>> selFeedList(@PathVariable(name = "id") Long cateSlct, @ModelAttribute FeedUrlParamDTO feedUrlParamDTO) {
        return DataResponseDTO.of(feedService.selFeedList(cateSlct, feedUrlParamDTO));
    }

    @GetMapping("/selFeedDetail/{id}")
    public DataResponseDTO<FeedDTO> selFeedDetail(@PathVariable(name = "id") Long feedId) {
        return DataResponseDTO.of(feedService.selFeedDetail(feedId));
    }

    @GetMapping("/selFeedLikeCnt")
    public DataResponseDTO<Long> selFeedLikeCnt(@ModelAttribute SelFeedLikeParamDTO selFeedLikeParamDTO) {
        return DataResponseDTO.of(feedService.selFeedLikeCnt(selFeedLikeParamDTO));
    }

    @GetMapping("/selIsInsFeedLike")
    public DataResponseDTO<String> selIsInsFeedLike(@ModelAttribute SelFeedLikeParamDTO selFeedLikeParamDTO, UserEntity userEntity) {
        return DataResponseDTO.of(feedService.selIsInsFeedLike(selFeedLikeParamDTO, userEntity));
    }

    @GetMapping("/selFeedCommentCnt")
    public Long selCommentCnt(@ModelAttribute SelFeedCommentParamDTO selFeedCommentParamDTO) {
        return feedService.selCommentCnt(selFeedCommentParamDTO);
    }

    @GetMapping("/selFeedComment/{id}")
    public List<FeedCommentDTO> selFeedComment(@PathVariable(name = "id") Long feedId, @ModelAttribute FeedUrlParamDTO feedUrlParamDTO) {
        return feedService.selFeedComment(feedId, feedUrlParamDTO);
    }

    @PostMapping("/ctf/insFeed")
    public Integer insFeed(@Valid @RequestBody InsFeedParamDTO insFeedParamDTO, BindingResult bindingResult, UserEntity userEntity) {
        if (bindingResult.hasErrors()) {
            log.error("BindingResult Error: {}", insFeedParamDTO.getFeedTitle());
            return -11;
        }

        return feedService.insFeed(insFeedParamDTO, userEntity);
    }

    @PostMapping("/ctf/insFeedLike")
    public Integer insFeedLike(@RequestBody InsFeedLikeParamDTO insFeedLikeParamDTO, UserEntity userEntity) {
        return feedService.insFeedLike(insFeedLikeParamDTO, userEntity);
    }

    @PostMapping("/ctf/insFeedComment")
    public void insFeedComment(@RequestBody InsFeedCommentParamDTO insFeedCommentParamDTO, UserEntity userEntity) {
        feedService.insFeedComment(insFeedCommentParamDTO, userEntity);
    }

    @PostMapping("/ctf/updFeed")
    public void updFeed(@RequestBody UpdFeedParamDTO updFeedParamDTO) {
        feedService.updFeed(updFeedParamDTO);
    }

    @PostMapping("/ctf/delFeed")
    public Integer delFeed(@Valid @RequestBody DelFeedParamDTO delFeedParamDTO, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            log.error("BindingResult Error: {}", delFeedParamDTO.getFeedId());
            return -11;
        }

        return feedService.delFeed(delFeedParamDTO);
    }

}
