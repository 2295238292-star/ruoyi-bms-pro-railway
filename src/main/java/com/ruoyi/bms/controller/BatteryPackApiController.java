package com.ruoyi.bms.controller;

import com.ruoyi.bms.entity.BatteryPack;
import com.ruoyi.bms.service.BatteryPackService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/packs")
public class BatteryPackApiController {

    private final BatteryPackService service;

    public BatteryPackApiController(BatteryPackService service) {
        this.service = service;
    }

    @GetMapping
    public List<BatteryPack> list(@RequestParam(value = "keyword", required = false) String keyword) {
        return service.findAll(keyword);
    }

    @GetMapping("/{id}")
    public BatteryPack get(@PathVariable Long id) {
        return service.getById(id);
    }
}
