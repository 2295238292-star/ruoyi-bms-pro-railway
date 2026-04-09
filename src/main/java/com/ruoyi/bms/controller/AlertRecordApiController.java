package com.ruoyi.bms.controller;

import com.ruoyi.bms.entity.AlertRecord;
import com.ruoyi.bms.service.AlertRecordService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alerts")
public class AlertRecordApiController {

    private final AlertRecordService service;

    public AlertRecordApiController(AlertRecordService service) {
        this.service = service;
    }

    @GetMapping
    public List<AlertRecord> list(@RequestParam(value = "keyword", required = false) String keyword) {
        return service.findAll(keyword);
    }

    @GetMapping("/{id}")
    public AlertRecord get(@PathVariable Long id) {
        return service.getById(id);
    }
}
