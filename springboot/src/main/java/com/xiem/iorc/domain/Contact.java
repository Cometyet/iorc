package com.xiem.iorc.domain;

import com.xiem.system.general.annotation.Excel;
import com.xiem.system.general.core.domain.BaseEntity;
import lombok.*;

/**
 * 留言反馈对象 contact
 *
 * @author Xiem
 * @date 2025-11-13
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Contact extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 留言反馈ID */
    private String contactId;

    /** 姓名 */
    @Excel(name = "姓名")
    private String name;

    /** 邮箱 */
    @Excel(name = "邮箱")
    private String email;

    /** 留言内容 */
    @Excel(name = "留言内容")
    private String message;

    /** 留言人用户ID */
    @Excel(name = "留言人用户ID")
    private Long userId;

    //留言人用户名
    private String userName;


}
