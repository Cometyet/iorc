package com.xiem.iorc.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 博客数据
 * 博客数,收藏数,点赞数,评论数,用户昵称,头像
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MyBlogData {
    private Integer blogCount; //博客数
    private Integer collectCount; //收藏数
    private Integer bloglikeCount; //点赞数
    private Integer commentCount; //评论数
    private String nickName; //用户昵称
    private String avatar; //头像
}
