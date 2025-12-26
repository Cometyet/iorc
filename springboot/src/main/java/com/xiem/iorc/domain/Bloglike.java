package com.xiem.iorc.domain;

import com.xiem.system.general.annotation.Excel;
import com.xiem.system.general.core.domain.BaseEntity;
import lombok.*;

/**
 * 博客点赞对象 bloglike
 *
 * @author xiem
 * @date 2025-11-26
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Bloglike extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 博客点赞ID */
    private String bloglikeId;

    /** 博客ID */
    @Excel(name = "博客ID")
    private String blogId;

    /** 用户ID */
    @Excel(name = "用户ID")
    private Long userId;

    /** 博客名称 */
    @Excel(name = "博客名称")
    private String title;

    /** 用户昵称 */
    @Excel(name = "用户昵称")
    private String nickName;


}
