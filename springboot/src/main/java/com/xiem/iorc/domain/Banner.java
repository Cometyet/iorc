package com.xiem.iorc.domain;

import com.xiem.system.general.annotation.Excel;
import com.xiem.system.general.core.domain.BaseEntity;
import lombok.*;

/**
 * 轮播图对象 banner
 *
 * @author Xiem
 * @date 2025-11-13
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Banner extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 轮播图ID */
    private String bannerId;

    /** 标题 */
    @Excel(name = "标题")
    private String title;

    /** 描述 */
    @Excel(name = "描述")
    private String description;

    /** 图片 */
    @Excel(name = "图片")
    private String image;

    /** 排序 */
    @Excel(name = "排序")
    private Long sort;


}
