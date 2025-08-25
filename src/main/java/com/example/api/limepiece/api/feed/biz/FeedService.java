package com.example.api.limepiece.api.feed.biz;

import com.example.api.auth.rep.jpa.user.UserEntity;
import com.example.api.common.utils.RequestUtils;
import com.example.api.limepiece.api.feed.dto.*;
import com.example.api.limepiece.rep.jpa.category.CategoryEntity;
import com.example.api.limepiece.rep.jpa.categoryfeed.CategoryFeedEntity;
import com.example.api.limepiece.rep.jpa.categoryfeed.CategoryFeedRepository;
import com.example.api.limepiece.rep.jpa.feed.FeedDTO;
import com.example.api.limepiece.rep.jpa.feed.FeedEntity;
import com.example.api.limepiece.rep.jpa.feed.FeedRepository;
import com.example.api.limepiece.rep.jpa.feedcomment.FeedCommentDTO;
import com.example.api.limepiece.rep.jpa.feedcomment.FeedCommentEntity;
import com.example.api.limepiece.rep.jpa.feedcomment.FeedCommentEntityRepository;
import com.example.api.limepiece.rep.jpa.feedlike.FeedLikeEntityRepository;
import com.example.api.limepiece.rep.jpa.feedpicture.FeedPictureEntity;
import com.example.api.limepiece.rep.jpa.feedpicture.FeedPictureRepository;
import com.example.api.limepiece.rep.jpa.feedvisit.FeedVisitEntity;
import com.example.api.limepiece.rep.jpa.feedvisit.FeedVisitEntityRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class FeedService {

    private final CategoryFeedRepository categoryFeedRepository;
    private final FeedRepository feedRepository;
    private final FeedPictureRepository feedPictureRepository;
    private final FeedLikeEntityRepository feedLikeEntityRepository;
    private final FeedCommentEntityRepository feedCommentEntityRepository;
    private final FeedVisitEntityRepository feedVisitEntityRepository;

    public List<FeedDTO> selFeedList(Long cateSlct, FeedUrlParamDTO feedUrlParamDTO) {
        int pageNo = feedUrlParamDTO.getPageNo();
        int pagePerCnt = feedUrlParamDTO.getPagePerCnt();

        Pageable pageable = PageRequest.of(pageNo, pagePerCnt, Direction.DESC, "createDate");
        if (cateSlct == 1) {
            return feedRepository.findAll(pageable).getContent().stream()
                    .map(s -> new FeedDTO(s))
                    .collect(Collectors.toList());
        }
        return feedRepository.findByCategoryFeedEntity_CategoryFeedId(cateSlct, pageable).stream()
                .map(s -> new FeedDTO(s))
                .collect(Collectors.toList());
    }

    public FeedDTO selFeedDetail(Long feedId) {
        feedVisitEntityRepository.save(FeedVisitEntity.builder().feedVisitIp(RequestUtils.getClientIP()).feedEntity(FeedEntity.builder().feedId(feedId).build()).build());
        FeedEntity feedEntity = feedRepository.findById(feedId).orElseGet(FeedEntity::new);
        return new FeedDTO(feedEntity);
    }

    public Long selFeedLikeCnt(SelFeedLikeParamDTO selFeedLikeParamDTO) {
        return feedLikeEntityRepository.countByFeedEntity_FeedId(selFeedLikeParamDTO.getFeedId());
    }

    public String selIsInsFeedLike(SelFeedLikeParamDTO selFeedLikeParamDTO, UserEntity userEntity) {
        Long cnt = feedLikeEntityRepository.countByFeedEntity_FeedIdAndUserEntity_Id(selFeedLikeParamDTO.getFeedId(), userEntity.getId());
        if (cnt > 0) {
            return "y";
        }
        return "n";
    }

    public Long selCommentCnt(SelFeedCommentParamDTO selFeedCommentParamDTO) {
        return feedCommentEntityRepository.countByFeedEntity_FeedId(selFeedCommentParamDTO.getFeedId());
    }

    public List<FeedCommentDTO> selFeedComment(Long feedId, FeedUrlParamDTO feedUrlParamDTO) {
        int pageNo = feedUrlParamDTO.getPageNo();
        int pagePerCnt = feedUrlParamDTO.getPagePerCnt();

        Pageable pageable = PageRequest.of(pageNo, pagePerCnt, Direction.DESC, "createDate");
        return feedCommentEntityRepository.findByFeedEntity_FeedId(feedId, pageable).stream()
                .map(s -> new FeedCommentDTO(s))
                .collect(Collectors.toList());
    }

    @Transactional
    public Integer insFeed(InsFeedParamDTO insFeedParamDTO, UserEntity userEntity) {
        log.error("feedForm : {}", insFeedParamDTO);

        List<String> categoryFeed = new ArrayList<>();
        List<String> feedPicture = new ArrayList<>();

        if (insFeedParamDTO.getCategoryFeed() != null) {
            categoryFeed = Arrays.asList(insFeedParamDTO.getCategoryFeed());
        }

        if (insFeedParamDTO.getFeedPicture() != null) {
            feedPicture = Arrays.asList(insFeedParamDTO.getFeedPicture());
        }

        FeedEntity feedVO = FeedEntity.builder()
                .feedTitle(insFeedParamDTO.getFeedTitle())
                .feedContent(insFeedParamDTO.getFeedContent())
                .feedShort(insFeedParamDTO.getFeedShort())
                .userEntity(userEntity)
                .build();

        categoryFeed
                .forEach(s -> feedVO.addCategoryFeedEntity(CategoryFeedEntity.builder()
                        .categoryEntity(CategoryEntity.builder().categoryId(Long.valueOf(s)).build())
                        .feedEntity(feedVO)
                        .build()));

        feedPicture
                .forEach(s -> feedVO.addFeedPictureEntity(FeedPictureEntity.builder()
                        .feedPictureContent(s)
                        .feedEntity(feedVO)
                        .build()));

        feedRepository.save(feedVO);

        return 1;
    }

    @Transactional
    public Integer delFeed(DelFeedParamDTO delFeedParamDTO) {
        try {
            feedRepository.deleteById(delFeedParamDTO.getFeedId());
            return 1;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    @Transactional
    public int insFeedLike(InsFeedLikeParamDTO insFeedLikeParamDTO, UserEntity userEntity) {
        try {
            FeedEntity feedEntity = FeedEntity.builder().feedId(insFeedLikeParamDTO.getFeedId()).build();
//            FeedLikeEntity feedLikeEntity = FeedLikeEntity.builder().feedEntity(feedEntity).userEntity(userEntity).build();
//
//            Optional<FeedLikeEntity> byUserEntityUserIdAndFeedEntityFeedId = feedLikeEntityRepository.findByUserEntity_UserIdAndFeedEntity_FeedId(userEntity.getId(), insFeedLikeParamDTO.getFeedId());
//            if (byUserEntityUserIdAndFeedEntityFeedId.isPresent()) {
//                feedLikeEntityRepository.deleteById(byUserEntityUserIdAndFeedEntityFeedId.orElseGet(FeedLikeEntity::new).getFeedLikeId());
//            } else {
//                feedLikeEntityRepository.save(feedLikeEntity);
//            }

            return 1;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }

    }

    @Transactional
    public void insFeedComment(InsFeedCommentParamDTO insFeedCommentParamDTO, UserEntity userEntity) {
        FeedCommentEntity feedCommentEntity = FeedCommentEntity.builder()
                .feedCommentContent(insFeedCommentParamDTO.getFeedCommentContent())
                .feedEntity(FeedEntity.builder().feedId(insFeedCommentParamDTO.getFeedId()).build())
                .userEntity(userEntity)
                .build();

        feedCommentEntityRepository.save(feedCommentEntity);
    }

    @Transactional
    public void updFeed(UpdFeedParamDTO updFeedParamDTO) {
        feedPictureRepository.deleteByFeedEntity_FeedId(updFeedParamDTO.getFeedId());
        FeedEntity feedEntity = feedRepository.findById(updFeedParamDTO.getFeedId()).orElseGet(FeedEntity::new);

        feedEntity.updFeedEntity(
                updFeedParamDTO.getFeedTitle(),
                updFeedParamDTO.getFeedContent(),
                updFeedParamDTO.getFeedShort(),
                Arrays.asList(updFeedParamDTO.getCategoryFeed()),
                Arrays.asList(updFeedParamDTO.getFeedPicture())
        );
        feedRepository.save(feedEntity);
    }
}
