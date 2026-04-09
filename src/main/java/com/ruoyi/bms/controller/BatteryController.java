package com.ruoyi.bms.controller;

import com.ruoyi.bms.entity.Battery;
import com.ruoyi.bms.service.BatteryService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/batteries")
public class BatteryController {

    private final BatteryService service;

    public BatteryController(BatteryService service) {
        this.service = service;
    }

    @GetMapping
    public String list(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
        model.addAttribute("items", service.findAll(keyword));
        model.addAttribute("keyword", keyword);
        model.addAttribute("pageTitle", "电池台账管理");
        model.addAttribute("activeMenu", "batteries");
        return "batteries/list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("battery", new Battery());
        model.addAttribute("pageTitle", "新增电池台账");
        model.addAttribute("activeMenu", "batteries");
        return "batteries/form";
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("battery") Battery entity, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", "新增电池台账");
            model.addAttribute("activeMenu", "batteries");
            return "batteries/form";
        }
        service.save(entity);
        return "redirect:/batteries";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("battery", service.getById(id));
        model.addAttribute("pageTitle", "编辑电池台账");
        model.addAttribute("activeMenu", "batteries");
        return "batteries/form";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id, @Valid @ModelAttribute("battery") Battery entity, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", "编辑电池台账");
            model.addAttribute("activeMenu", "batteries");
            return "batteries/form";
        }
        entity.setId(id);
        service.save(entity);
        return "redirect:/batteries";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteById(id);
        return "redirect:/batteries";
    }
}
