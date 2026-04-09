package com.ruoyi.bms.service;

import com.ruoyi.bms.entity.AlertRecord;
import com.ruoyi.bms.repository.AlertRecordRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class AlertRecordService {

    private final AlertRecordRepository repository;

    public AlertRecordService(AlertRecordRepository repository) {
        this.repository = repository;
    }

    public List<AlertRecord> findAll(String keyword) {
        List<AlertRecord> data = repository.findAll(Sort.by(Sort.Direction.DESC, "alertTime"));
        if (keyword == null || keyword.isBlank()) {
            return data;
        }
        String q = keyword.toLowerCase(Locale.ROOT);
        return data.stream()
                .filter(item -> safe(item.getAlertCode()).contains(q)
                        || safe(item.getAlertType()).contains(q)
                        || safe(item.getSourceCode()).contains(q)
                        || safe(item.getAlertLevel()).contains(q))
                .toList();
    }

    public AlertRecord getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new NoSuchElementException("告警数据不存在"));
    }

    public AlertRecord save(AlertRecord entity) {
        return repository.save(entity);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    public long count() {
        return repository.count();
    }

    public long countUnhandled() {
        return repository.findAll().stream()
                .filter(item -> Boolean.FALSE.equals(item.getHandled()) || item.getHandled() == null)
                .count();
    }

    private String safe(String value) {
        return Optional.ofNullable(value).orElse("").toLowerCase(Locale.ROOT);
    }
}
