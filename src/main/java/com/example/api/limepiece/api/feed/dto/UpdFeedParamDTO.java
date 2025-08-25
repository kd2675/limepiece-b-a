package com.example.api.limepiece.api.feed.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdFeedParamDTO {
    private long feedId;
    private String feedTitle;
    private String feedContent;
    private String feedShort;
    private String[] categoryFeed;
    private String[] feedPicture;

}
