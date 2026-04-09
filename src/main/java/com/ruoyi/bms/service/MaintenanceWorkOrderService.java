package com.ruoyi.bms.service;

import com.ruoyi.bms.entity.MaintenanceWorkOrder;
import com.ruoyi.bms.repository.MaintenanceWorkOrderRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class MaintenanceWorkOrderService {

    private final MaintenanceWorkOrderRepository repository;

    public MaintenanceWorkOrderService(MaintenanceWorkOrderRepository repository) {
        this.repository = repository;
    }

    public List<MaintenanceWorkOrder> findAll(String keyword) {
        List<MaintenanceWorkOrder> data = repository.findAll(Sort.by(Sort.Direction.DESC, "planTime"));
        if (keyword == null || keyword.isBlank()) {
            return data;
        }
        String q = keyword.toLowerCase(Locale.ROOT);
        return data.stream()
                .filter(item -> safe(item.getWorkOrderNo()).contains(q)
                        || safe(item.getTitle()).contains(q)
                        || safe(item.getTargetCode()).contains(q)
                        || safe(item.getStatus()).contains(q)
                        || safe(item.getAssignee()).contains(q))
                .toList();
    }

    public MaintenanceWorkOrder getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new NoSuchElementException("工单数据不存在"));
    }

    public MaintenanceWorkOrder save(MaintenanceWorkOrder entity) {
        return repository.save(entity);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    public long count() {
        return repository.count();
    }

    public long countPending() {
        return repository.findAll().stream()
                .filter(item -> item.getStatus() != null && !"已完成".equals(item.getStatus()))
                .count();
    }

    private String safe(String value) {
        return Optional.ofNullable(value).orElse("").toLowerCase(Locale.ROOT);
    }
}
