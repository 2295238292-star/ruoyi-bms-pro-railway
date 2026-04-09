package com.ruoyi.bms.config;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class GlobalModelAttributeConfig {

    @ModelAttribute("systemName")
    public String systemName() {
        return "电池管理系统";
    }
}
