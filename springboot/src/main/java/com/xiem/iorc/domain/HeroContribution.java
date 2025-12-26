package com.xiem.iorc.domain;

import com.xiem.system.general.annotation.Excel;
import com.xiem.system.general.core.domain.BaseEntity;
import lombok.*;
/**
 * 传承贡献对象 hero_contribution
 *
 * @author Xiem
 * @date 2025-11-13
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class HeroContribution extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 传承贡献ID */
    private Long contributionId;

    /** 英雄ID */
    @Excel(name = "英雄ID")
    private String heroId;

    /** 贡献内容 */
    @Excel(name = "贡献内容")
    private String content;


}
