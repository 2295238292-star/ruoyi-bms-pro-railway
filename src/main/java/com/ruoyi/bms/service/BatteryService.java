package com.ruoyi.bms.service;

import com.ruoyi.bms.entity.Battery;
import com.ruoyi.bms.repository.BatteryRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class BatteryService {

    private final BatteryRepository repository;

    public BatteryService(BatteryRepository repository) {
        this.repository = repository;
    }

    public List<Battery> findAll(String keyword) {
        List<Battery> data = repository.findAll(Sort.by(Sort.Direction.ASC, "batteryCode"));
        if (keyword == null || keyword.isBlank()) {
            return data;
        }
        String q = keyword.toLowerCase(Locale.ROOT);
        return data.stream()
                .filter(item -> safe(item.getBatteryCode()).contains(q)
                        || safe(item.getModel()).contains(q)
                        || safe(item.getManufacturer()).contains(q)
                        || safe(item.getStatus()).contains(q))
                .toList();
    }

    public Battery getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new NoSuchElementException("电池数据不存在"));
    }

    public Battery save(Battery entity) {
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
