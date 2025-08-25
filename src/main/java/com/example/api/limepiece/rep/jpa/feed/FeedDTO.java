package com.example.api.limepiece.rep.jpa.feed;

import com.example.api.auth.rep.jpa.user.UserDTO;
import com.example.api.limepiece.rep.jpa.categoryfeed.CategoryFeedDTO;
import com.example.api.limepiece.rep.jpa.feedpicture.FeedPictureDTO;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Data
public class FeedDTO {
    private Long feedId;
    private String feedTitle;
    private String feedContent;
    private String feedShort;
    private LocalDateTime createDate;
    private LocalDateTime updateDate;
    private UserDTO userDTO;
    private List<CategoryFeedDTO> categoryFeedDTOList;
    private List<FeedPictureDTO> feedPictureDTOList;
    public FeedDTO(FeedEntity feedEntity) {
        this.feedId = feedEntity.getFeedId();
        this.feedTitle = feedEntity.getFeedTitle();
        this.feedContent = feedEntity.getFeedContent();
        this.feedShort = feedEntity.getFeedShort();
        this.createDate = feedEntity.getCreateDate();
        this.updateDate = feedEntity.getUpdateDate();
        this.userDTO = new UserDTO(feedEntity.getUserEntity());
        this.categoryFeedDTOList = feedEntity.getCategoryFeedEntity().stream()
                .map(CategoryFeedDTO::new)
                .collect(Collectors.toList());
        this.feedPictureDTOList = feedEntity.getFeedPictureEntityList().stream()
                .map(FeedPictureDTO::new)
                .collect(Collectors.toList());
    }

}
