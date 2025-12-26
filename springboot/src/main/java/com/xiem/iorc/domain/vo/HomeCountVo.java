package com.xiem.iorc.domain.vo;

import lombok.Data;

/**
 * 首页顶部数据统计VO
 */
@Data
public class HomeCountVo {
    private Integer resourcesCount; //红色资源数
    private Integer heroCount; //英雄数
    private Integer newsCount; //红色动态数
    private Integer userCount; //用户数
}