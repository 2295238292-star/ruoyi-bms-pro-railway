package com.ruoyi.bms.entity;

import com.ruoyi.bms.common.BaseEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;


import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "bms_charge_discharge_record")
public class ChargeDischargeRecord extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "记录编号不能为空")
    @Column(name = "record_no", nullable = false, unique = true, length = 64)
    private String recordNo;

    @Column(name = "battery_code", length = 64)
    private String batteryCode;

    @Column(name = "operation_type", length = 32)
    private String operationType;

    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    @Column(name = "start_time")
    private LocalDateTime startTime;

    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    @Column(name = "end_time")
    private LocalDateTime endTime;

    @Column(name = "avg_current")
    private BigDecimal avgCurrent;

    @Column(name = "max_voltage")
    private BigDecimal maxVoltage;

    @Column(name = "min_voltage")
    private BigDecimal minVoltage;

    @Column(name = "energy_kwh")
    private BigDecimal energyKwh;

    @Column(name = "operator_name", length = 64)
    private String operatorName;

    @Column(length = 255)
    private String remark;

    public Long getId() {
        return id;
    }

    public String getRecordNo() {
        return recordNo;
    }

    public void setRecordNo(String recordNo) {
        this.recordNo = recordNo;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBatteryCode() {
        return batteryCode;
    }

    public void setBatteryCode(String batteryCode) {
        this.batteryCode = batteryCode;
    }

    public String getOperationType() {
        return operationType;
    }

    public void setOperationType(String operationType) {
        this.operationType = operationType;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public BigDecimal getAvgCurrent() {
        return avgCurrent;
    }

    public void setAvgCurrent(BigDecimal avgCurrent) {
        this.avgCurrent = avgCurrent;
    }

    public BigDecimal getMaxVoltage() {
        return maxVoltage;
    }

    public void setMaxVoltage(BigDecimal maxVoltage) {
        this.maxVoltage = maxVoltage;
    }

    public BigDecimal getMinVoltage() {
        return minVoltage;
    }

    public void setMinVoltage(BigDecimal minVoltage) {
        this.minVoltage = minVoltage;
    }

    public BigDecimal getEnergyKwh() {
        return energyKwh;
    }

    public void setEnergyKwh(BigDecimal energyKwh) {
        this.energyKwh = energyKwh;
    }

    public String getOperatorName() {
        return operatorName;
    }

    public void setOperatorName(String operatorName) {
        this.operatorName = operatorName;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }
}
