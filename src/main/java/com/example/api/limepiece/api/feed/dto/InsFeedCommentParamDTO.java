package com.example.api.limepiece.api.feed.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InsFeedCommentParamDTO {
    private String feedCommentContent;
    private Long feedId;
}
