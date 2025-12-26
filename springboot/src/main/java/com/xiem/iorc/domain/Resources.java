package com.xiem.iorc.domain;

import com.xiem.system.general.annotation.Excel;
import com.xiem.system.general.core.domain.BaseEntity;
import lombok.*;

/**
 * 红色资源对象 resources
 *
 * @author Xiem
 * @date 2025-11-12
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Resources extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 红色资源ID */
    private String resourcesId;

    /** 项目名称 */
    @Excel(name = "项目名称")
    private String title;

    /** 项目简介 */
    @Excel(name = "项目简介")
    private String description;

    /** 详细介绍 */
    @Excel(name = "详细介绍")
    private String detailDescription;

    /** 图片 */
    @Excel(name = "图片")
    private String image;

    /** 所在地 */
    @Excel(name = "所在地")
    private String location;

    /** 类别 */
    @Excel(name = "类别")
    private String category;

    /** 保护级别 */
    @Excel(name = "保护级别")
    private String level;


}
