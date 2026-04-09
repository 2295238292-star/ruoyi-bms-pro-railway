package com.ruoyi.bms.controller;

import com.ruoyi.bms.entity.Battery;
import com.ruoyi.bms.service.BatteryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/batteries")
public class BatteryApiController {

    private final BatteryService service;

    public BatteryApiController(BatteryService service) {
        this.service = service;
    }

    @GetMapping
    public List<Battery> list(@RequestParam(value = "keyword", required = false) String keyword) {
        return service.findAll(keyword);
    }

    @GetMapping("/{id}")
    public Battery get(@PathVariable Long id) {
        return service.getById(id);
    }
}
