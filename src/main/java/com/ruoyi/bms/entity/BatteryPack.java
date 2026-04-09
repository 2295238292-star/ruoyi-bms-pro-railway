package com.ruoyi.bms.entity;

import com.ruoyi.bms.common.BaseEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;


import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "bms_battery_pack")
public class BatteryPack extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "电池包编码不能为空")
    @Column(name = "pack_code", nullable = false, unique = true, length = 64)
    private String packCode;

    @Column(name = "station_name", length = 128)
    private String stationName;

    @Column(length = 128)
    private String location;

    @Min(0)
    @Column(name = "battery_count")
    private Integer batteryCount;

    @DecimalMin("0.0")
    @Column(name = "pack_voltage")
    private BigDecimal packVoltage;

    @Column(name = "pack_current")
    private BigDecimal packCurrent;

    private BigDecimal temperature;

    @DecimalMin("0.0")
    @DecimalMax("100.0")
    private BigDecimal soc;

    @DecimalMin("0.0")
    @DecimalMax("100.0")
    private BigDecimal soh;

    @Column(name = "run_status", length = 32)
    private String runStatus;

    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    @Column(name = "last_sync_time")
    private LocalDateTime lastSyncTime;

    public Long getId() {
        return id;
    }

    public String getPackCode() {
        return packCode;
    }

    public void setPackCode(String packCode) {
        this.packCode = packCode;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStationName() {
        return stationName;
    }

    public void setStationName(String stationName) {
        this.stationName = stationName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Integer getBatteryCount() {
        return batteryCount;
    }

    public void setBatteryCount(Integer batteryCount) {
        this.batteryCount = batteryCount;
    }

    public BigDecimal getPackVoltage() {
        return packVoltage;
    }

    public void setPackVoltage(BigDecimal packVoltage) {
        this.packVoltage = packVoltage;
    }

    public BigDecimal getPackCurrent() {
        return packCurrent;
    }

    public void setPackCurrent(BigDecimal packCurrent) {
        this.packCurrent = packCurrent;
    }

    public BigDecimal getTemperature() {
        return temperature;
    }

    public void setTemperature(BigDecimal temperature) {
        this.temperature = temperature;
    }

    public BigDecimal getSoc() {
        return soc;
    }

    public void setSoc(BigDecimal soc) {
        this.soc = soc;
    }

    public BigDecimal getSoh() {
        return soh;
    }

    public void setSoh(BigDecimal soh) {
        this.soh = soh;
    }

    public String getRunStatus() {
        return runStatus;
    }

    public void setRunStatus(String runStatus) {
        this.runStatus = runStatus;
    }

    public LocalDateTime getLastSyncTime() {
        return lastSyncTime;
    }

    public void setLastSyncTime(LocalDateTime lastSyncTime) {
        this.lastSyncTime = lastSyncTime;
    }
}
