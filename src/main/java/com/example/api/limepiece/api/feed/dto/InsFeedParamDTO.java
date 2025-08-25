package com.example.api.limepiece.api.feed.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InsFeedParamDTO {
    @NotNull
    private String feedTitle;

    @NotNull
    private String feedContent;

    @NotNull
    private String feedShort;
    private String[] categoryFeed;
    private String[] feedPicture;

}
