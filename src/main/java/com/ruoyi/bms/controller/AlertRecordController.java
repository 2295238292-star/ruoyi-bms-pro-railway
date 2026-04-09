package com.ruoyi.bms.controller;

import com.ruoyi.bms.entity.AlertRecord;
import com.ruoyi.bms.service.AlertRecordService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/alerts")
public class AlertRecordController {

    private final AlertRecordService service;

    public AlertRecordController(AlertRecordService service) {
        this.service = service;
    }

    @GetMapping
    public String list(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
        model.addAttribute("items", service.findAll(keyword));
        model.addAttribute("keyword", keyword);
        model.addAttribute("pageTitle", "告警管理");
        model.addAttribute("activeMenu", "alerts");
        return "alerts/list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("alert", new AlertRecord());
        model.addAttribute("pageTitle", "新增告警");
        model.addAttribute("activeMenu", "alerts");
        return "alerts/form";
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("alert") AlertRecord entity, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", "新增告警");
            model.addAttribute("activeMenu", "alerts");
            return "alerts/form";
        }
        service.save(entity);
        return "redirect:/alerts";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("alert", service.getById(id));
        model.addAttribute("pageTitle", "编辑告警");
        model.addAttribute("activeMenu", "alerts");
        return "alerts/form";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id, @Valid @ModelAttribute("alert") AlertRecord entity, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", "编辑告警");
            model.addAttribute("activeMenu", "alerts");
            return "alerts/form";
        }
        entity.setId(id);
        service.save(entity);
        return "redirect:/alerts";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteById(id);
        return "redirect:/alerts";
    }
}
