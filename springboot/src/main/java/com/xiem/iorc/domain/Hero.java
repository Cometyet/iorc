package com.xiem.iorc.domain;

import java.util.List;
import com.xiem.system.general.annotation.Excel;
import com.xiem.system.general.core.domain.BaseEntity;
import lombok.*;

/**
 * 英雄对象 hero
 *
 * @author Xiem
 * @date 2025-11-13
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Hero extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 英雄ID */
    private String heroId;

    /** 姓名 */
    @Excel(name = "姓名")
    private String name;

    /** 人物简介 */
    @Excel(name = "人物简介")
    private String intro;

    /** 位置 */
    @Excel(name = "位置")
    private String location;

    /** 照片 */
    @Excel(name = "照片")
    private String image;

    /** 传承贡献信息 */
    private List<HeroContribution> heroContributionList;


}
