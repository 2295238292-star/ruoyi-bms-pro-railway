package com.ruoyi.bms.controller;

import com.ruoyi.bms.entity.MaintenanceWorkOrder;
import com.ruoyi.bms.service.MaintenanceWorkOrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/workorders")
public class MaintenanceWorkOrderApiController {

    private final MaintenanceWorkOrderService service;

    public MaintenanceWorkOrderApiController(MaintenanceWorkOrderService service) {
        this.service = service;
    }

    @GetMapping
    public List<MaintenanceWorkOrder> list(@RequestParam(value = "keyword", required = false) String keyword) {
        return service.findAll(keyword);
    }

    @GetMapping("/{id}")
    public MaintenanceWorkOrder get(@PathVariable Long id) {
        return service.getById(id);
    }
}
