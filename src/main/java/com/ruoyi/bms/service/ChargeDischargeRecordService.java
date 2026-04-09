package com.ruoyi.bms.service;

import com.ruoyi.bms.entity.ChargeDischargeRecord;
import com.ruoyi.bms.repository.ChargeDischargeRecordRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class ChargeDischargeRecordService {

    private final ChargeDischargeRecordRepository repository;

    public ChargeDischargeRecordService(ChargeDischargeRecordRepository repository) {
        this.repository = repository;
    }

    public List<ChargeDischargeRecord> findAll(String keyword) {
        List<ChargeDischargeRecord> data = repository.findAll(Sort.by(Sort.Direction.DESC, "startTime"));
        if (keyword == null || keyword.isBlank()) {
            return data;
        }
        String q = keyword.toLowerCase(Locale.ROOT);
        return data.stream()
                .filter(item -> safe(item.getRecordNo()).contains(q)
                        || safe(item.getBatteryCode()).contains(q)
                        || safe(item.getOperationType()).contains(q)
                        || safe(item.getOperatorName()).contains(q))
                .toList();
    }

    public ChargeDischargeRecord getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new NoSuchElementException("充放电记录不存在"));
    }

    public ChargeDischargeRecord save(ChargeDischargeRecord entity) {
        return repository.save(entity);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    public long count() {
        return repository.count();
    }

    private String safe(String value) {
        return Optional.ofNullable(value).orElse("").toLowerCase(Locale.ROOT);
    }
}
