package com.xiem.system.controller;

import com.xiem.system.general.core.controller.BaseController;
import com.xiem.system.general.core.domain.AjaxResult;
import com.xiem.system.general.core.domain.model.RegisterBody;
import com.xiem.system.general.utils.StringUtils;
import com.xiem.system.configure.web.service.SysRegisterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * 注册验证
 *
 * @author Xiem
 */
@RestController
public class SysRegisterController extends BaseController
{
    @Autowired
    private SysRegisterService registerService;

    @PostMapping("/register")
    public AjaxResult register(@RequestBody RegisterBody user)
    {
        String msg = registerService.register(user);
        return StringUtils.isEmpty(msg) ? success() : error(msg);
    }
}
