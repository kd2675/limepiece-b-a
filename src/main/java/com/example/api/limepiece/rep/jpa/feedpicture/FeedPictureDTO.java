package com.example.api.limepiece.rep.jpa.feedpicture;

import lombok.Data;

@Data
public class FeedPictureDTO {
    private Long feedPictureId;
    private String feedPictureContent;

    public FeedPictureDTO(FeedPictureEntity feedPictureEntity) {
        this.feedPictureId = feedPictureEntity.getFeedPictureId();
        this.feedPictureContent = feedPictureEntity.getFeedPictureContent();
    }
}
