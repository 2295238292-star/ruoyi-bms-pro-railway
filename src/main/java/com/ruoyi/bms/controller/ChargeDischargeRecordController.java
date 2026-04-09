package com.ruoyi.bms.controller;

import com.ruoyi.bms.entity.ChargeDischargeRecord;
import com.ruoyi.bms.service.ChargeDischargeRecordService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/records")
public class ChargeDischargeRecordController {

    private final ChargeDischargeRecordService service;

    public ChargeDischargeRecordController(ChargeDischargeRecordService service) {
        this.service = service;
    }

    @GetMapping
    public String list(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
        model.addAttribute("items", service.findAll(keyword));
        model.addAttribute("keyword", keyword);
        model.addAttribute("pageTitle", "充放电记录管理");
        model.addAttribute("activeMenu", "records");
        return "records/list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("record", new ChargeDischargeRecord());
        model.addAttribute("pageTitle", "新增充放电记录");
        model.addAttribute("activeMenu", "records");
        return "records/form";
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("record") ChargeDischargeRecord entity, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", "新增充放电记录");
            model.addAttribute("activeMenu", "records");
            return "records/form";
        }
        service.save(entity);
        return "redirect:/records";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("record", service.getById(id));
        model.addAttribute("pageTitle", "编辑充放电记录");
        model.addAttribute("activeMenu", "records");
        return "records/form";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id, @Valid @ModelAttribute("record") ChargeDischargeRecord entity, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", "编辑充放电记录");
            model.addAttribute("activeMenu", "records");
            return "records/form";
        }
        entity.setId(id);
        service.save(entity);
        return "redirect:/records";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteById(id);
        return "redirect:/records";
    }
}
