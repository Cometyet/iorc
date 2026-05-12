package com.xiem.iorc.domain;

import com.xiem.system.general.annotation.Excel;
import com.xiem.system.general.core.domain.BaseEntity;
import lombok.*;

/**
 * 评论对象 comment
 *
 * @author xiem
 * @date 2025-11-26
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Comment extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 评论ID */
    private String commentId;

    /** 评论内容 */
    @Excel(name = "评论内容")
    private String content;

    /** 博客ID */
    @Excel(name = "博客ID")
    private String blogId;

    /** 用户ID */
    @Excel(name = "用户ID")
    private Long userId;

    /** 用户头像 */
    @Excel(name = "用户头像")
    private String avatar;

    /** 博客名称 */
    @Excel(name = "博客名称")
    private String title;

    /** 用户昵称 */
    @Excel(name = "用户昵称")
    private String nickName;

    /** 状态 (0正常 1待审核 2屏蔽/下架) */
    @Excel(name = "状态")
    private String status;

}
