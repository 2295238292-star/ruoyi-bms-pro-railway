package com.ruoyi.bms.controller;

import com.ruoyi.bms.service.DashboardService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping({"/", "/index"})
    public String index(Model model) {
        model.addAttribute("dashboard", dashboardService.getDashboardView());
        model.addAttribute("activeMenu", "dashboard");
        return "index";
    }

    @GetMapping("/screen")
    public String screen(Model model) {
        model.addAttribute("activeMenu", "screen");
        return "screen";
    }
}
