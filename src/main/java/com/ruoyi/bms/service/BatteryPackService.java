package com.ruoyi.bms.service;

import com.ruoyi.bms.entity.BatteryPack;
import com.ruoyi.bms.repository.BatteryPackRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class BatteryPackService {

    private final BatteryPackRepository repository;

    public BatteryPackService(BatteryPackRepository repository) {
        this.repository = repository;
    }

    public List<BatteryPack> findAll(String keyword) {
        List<BatteryPack> data = repository.findAll(Sort.by(Sort.Direction.ASC, "packCode"));
        if (keyword == null || keyword.isBlank()) {
            return data;
        }
        String q = keyword.toLowerCase(Locale.ROOT);
        return data.stream()
                .filter(item -> safe(item.getPackCode()).contains(q)
                        || safe(item.getStationName()).contains(q)
                        || safe(item.getLocation()).contains(q)
                        || safe(item.getRunStatus()).contains(q))
                .toList();
    }

    public BatteryPack getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new NoSuchElementException("电池包数据不存在"));
    }

    public BatteryPack save(BatteryPack entity) {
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
