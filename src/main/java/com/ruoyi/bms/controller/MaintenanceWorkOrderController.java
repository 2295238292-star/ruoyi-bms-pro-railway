package com.ruoyi.bms.controller;

import com.ruoyi.bms.entity.MaintenanceWorkOrder;
import com.ruoyi.bms.service.MaintenanceWorkOrderService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/workorders")
public class MaintenanceWorkOrderController {

    private final MaintenanceWorkOrderService service;

    public MaintenanceWorkOrderController(MaintenanceWorkOrderService service) {
        this.service = service;
    }

    @GetMapping
    public String list(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
        model.addAttribute("items", service.findAll(keyword));
        model.addAttribute("keyword", keyword);
        model.addAttribute("pageTitle", "运维工单管理");
        model.addAttribute("activeMenu", "workorders");
        return "workorders/list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("workorder", new MaintenanceWorkOrder());
        model.addAttribute("pageTitle", "新增运维工单");
        model.addAttribute("activeMenu", "workorders");
        return "workorders/form";
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("workorder") MaintenanceWorkOrder entity, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", "新增运维工单");
            model.addAttribute("activeMenu", "workorders");
            return "workorders/form";
        }
        service.save(entity);
        return "redirect:/workorders";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("workorder", service.getById(id));
        model.addAttribute("pageTitle", "编辑运维工单");
        model.addAttribute("activeMenu", "workorders");
        return "workorders/form";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id, @Valid @ModelAttribute("workorder") MaintenanceWorkOrder entity, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", "编辑运维工单");
            model.addAttribute("activeMenu", "workorders");
            return "workorders/form";
        }
        entity.setId(id);
        service.save(entity);
        return "redirect:/workorders";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteById(id);
        return "redirect:/workorders";
    }
}
