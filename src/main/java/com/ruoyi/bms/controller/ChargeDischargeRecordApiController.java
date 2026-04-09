package com.ruoyi.bms.controller;

import com.ruoyi.bms.entity.ChargeDischargeRecord;
import com.ruoyi.bms.service.ChargeDischargeRecordService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/records")
public class ChargeDischargeRecordApiController {

    private final ChargeDischargeRecordService service;

    public ChargeDischargeRecordApiController(ChargeDischargeRecordService service) {
        this.service = service;
    }

    @GetMapping
    public List<ChargeDischargeRecord> list(@RequestParam(value = "keyword", required = false) String keyword) {
        return service.findAll(keyword);
    }

    @GetMapping("/{id}")
    public ChargeDischargeRecord get(@PathVariable Long id) {
        return service.getById(id);
    }
}
