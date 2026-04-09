package com.ruoyi.bms.entity;

import com.ruoyi.bms.common.BaseEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;


import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "bms_battery")
public class Battery extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "电池编码不能为空")
    @Column(name = "battery_code", nullable = false, unique = true, length = 64)
    private String batteryCode;

    @NotBlank(message = "型号不能为空")
    @Column(length = 128)
    private String model;

    @Column(length = 128)
    private String manufacturer;

    @Column(name = "chemistry_type", length = 64)
    private String chemistryType;

    @DecimalMin(value = "0.0", message = "额定容量必须大于等于 0")
    @Column(name = "rated_capacity")
    private BigDecimal ratedCapacity;

    @DecimalMin(value = "0.0", message = "标称电压必须大于等于 0")
    @Column(name = "nominal_voltage")
    private BigDecimal nominalVoltage;

    @Min(value = 0, message = "循环次数不能为负数")
    @Column(name = "cycle_count")
    private Integer cycleCount;

    @DecimalMin(value = "0.0")
    @DecimalMax(value = "100.0")
    private BigDecimal soc;

    @DecimalMin(value = "0.0")
    @DecimalMax(value = "100.0")
    private BigDecimal soh;

    @Column(length = 32)
    private String status;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "install_date")
    private LocalDate installDate;

    @Column(length = 255)
    private String remark;

    public Long getId() {
        return id;
    }

    public String getBatteryCode() {
        return batteryCode;
    }

    public void setBatteryCode(String batteryCode) {
        this.batteryCode = batteryCode;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getChemistryType() {
        return chemistryType;
    }

    public void setChemistryType(String chemistryType) {
        this.chemistryType = chemistryType;
    }

    public BigDecimal getRatedCapacity() {
        return ratedCapacity;
    }

    public void setRatedCapacity(BigDecimal ratedCapacity) {
        this.ratedCapacity = ratedCapacity;
    }

    public BigDecimal getNominalVoltage() {
        return nominalVoltage;
    }

    public void setNominalVoltage(BigDecimal nominalVoltage) {
        this.nominalVoltage = nominalVoltage;
    }

    public Integer getCycleCount() {
        return cycleCount;
    }

    public void setCycleCount(Integer cycleCount) {
        this.cycleCount = cycleCount;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getInstallDate() {
        return installDate;
    }

    public void setInstallDate(LocalDate installDate) {
        this.installDate = installDate;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }
}
