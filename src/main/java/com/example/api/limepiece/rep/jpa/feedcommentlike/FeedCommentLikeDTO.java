package com.example.api.limepiece.rep.jpa.feedcommentlike;

import com.example.api.auth.rep.jpa.user.UserDTO;
import com.example.api.limepiece.rep.jpa.feedcomment.FeedCommentDTO;
import lombok.Data;

@Data
public class FeedCommentLikeDTO {
    private Long feedCommentLikeId;
    private FeedCommentDTO feedCommentDTO;
    private UserDTO userDTO;

    public FeedCommentLikeDTO(FeedCommentLikeEntity feedCommentLikeEntity) {
        this.feedCommentLikeId = feedCommentLikeEntity.getFeedCommentLikeId();
        this.feedCommentDTO = new FeedCommentDTO(feedCommentLikeEntity.getFeedCommentEntity());
        this.userDTO = new UserDTO(feedCommentLikeEntity.getUserEntity());
    }
}
