package com.xiem.iorc.domain;

import com.xiem.system.general.annotation.Excel;
import com.xiem.system.general.core.domain.BaseEntity;
import lombok.*;

/**
 * 博客对象 blog
 *
 * @author fast
 * @date 2025-11-23
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Blog extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 博客ID */
    private String blogId;

    /** 标题 */
    @Excel(name = "标题")
    private String title;

    /** 封面 */
    @Excel(name = "封面")
    private String cover;

    /** 内容 */
    @Excel(name = "内容")
    private String content;

    /** 类别 */
    @Excel(name = "类别")
    private String category;

    /** 观看量 */
    @Excel(name = "观看量")
    private Long views;

    /**
     * 创建人用户ID
     */
    @Excel(name = "创建人用户ID")
    private Long userId;

    /** 创建人 */
    @Excel(name = "创建人")
    private String nickName;

    /**
     * 点赞数
     */
    @Excel(name = "点赞数")
    private int blogLikeCount;

    /**
     * 收藏数
     */
    @Excel(name = "收藏数")
    private int collectCount;

    /**
     * 评论数
     */
    @Excel(name = "评论数")
    private int commentCount;

    /**
     * 状态 (0正常 1待审核 2屏蔽/下架)
     */
    @Excel(name = "状态")
    private String status;
}
