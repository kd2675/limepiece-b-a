package com.example.api.limepiece.rep.jpa.feedcomment;

import com.example.api.auth.rep.jpa.user.UserDTO;
import com.example.api.limepiece.rep.jpa.feed.FeedDTO;
import com.example.api.limepiece.rep.jpa.feedcommentlike.FeedCommentLikeDTO;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Data
public class FeedCommentDTO {
    private Long feeCommentId;
    private String feeCommentContent;
    private LocalDateTime createDate;
    private LocalDateTime updateDate;
    private FeedDTO feedDTO;
    private UserDTO userDTO;
    private List<FeedCommentLikeDTO> feedCommentLikeDTOList;

    public FeedCommentDTO(FeedCommentEntity feedCommentEntity) {
        this.feeCommentId = feedCommentEntity.getFeedCommentId();
        this.feeCommentContent = feedCommentEntity.getFeedCommentContent();
        this.createDate = feedCommentEntity.getCreateDate();
        this.updateDate = feedCommentEntity.getUpdateDate();
        this.feedDTO = new FeedDTO(feedCommentEntity.getFeedEntity());
        this.userDTO = new UserDTO(feedCommentEntity.getUserEntity());
        this.feedCommentLikeDTOList = feedCommentEntity.getFeedCommentLikeEntityList().stream()
                .map(FeedCommentLikeDTO::new)
                .collect(Collectors.toList());
    }
}
