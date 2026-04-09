package com.ruoyi.bms.controller;

import com.ruoyi.bms.entity.BatteryPack;
import com.ruoyi.bms.service.BatteryPackService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/packs")
public class BatteryPackController {

    private final BatteryPackService service;

    public BatteryPackController(BatteryPackService service) {
        this.service = service;
    }

    @GetMapping
    public String list(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
        model.addAttribute("items", service.findAll(keyword));
        model.addAttribute("keyword", keyword);
        model.addAttribute("pageTitle", "电池包监控");
        model.addAttribute("activeMenu", "packs");
        return "packs/list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("pack", new BatteryPack());
        model.addAttribute("pageTitle", "新增电池包监控");
        model.addAttribute("activeMenu", "packs");
        return "packs/form";
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("pack") BatteryPack entity, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", "新增电池包监控");
            model.addAttribute("activeMenu", "packs");
            return "packs/form";
        }
        service.save(entity);
        return "redirect:/packs";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("pack", service.getById(id));
        model.addAttribute("pageTitle", "编辑电池包监控");
        model.addAttribute("activeMenu", "packs");
        return "packs/form";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id, @Valid @ModelAttribute("pack") BatteryPack entity, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", "编辑电池包监控");
            model.addAttribute("activeMenu", "packs");
            return "packs/form";
        }
        entity.setId(id);
        service.save(entity);
        return "redirect:/packs";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteById(id);
        return "redirect:/packs";
    }
}
