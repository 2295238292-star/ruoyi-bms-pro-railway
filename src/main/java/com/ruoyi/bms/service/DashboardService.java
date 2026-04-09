package com.ruoyi.bms.service;

import com.ruoyi.bms.entity.AlertRecord;
import com.ruoyi.bms.entity.Battery;
import com.ruoyi.bms.entity.ChargeDischargeRecord;
import com.ruoyi.bms.entity.MaintenanceWorkOrder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class DashboardService {

    private final BatteryService batteryService;
    private final BatteryPackService batteryPackService;
    private final AlertRecordService alertRecordService;
    private final ChargeDischargeRecordService chargeDischargeRecordService;
    private final MaintenanceWorkOrderService maintenanceWorkOrderService;

    public DashboardService(BatteryService batteryService,
                            BatteryPackService batteryPackService,
                            AlertRecordService alertRecordService,
                            ChargeDischargeRecordService chargeDischargeRecordService,
                            MaintenanceWorkOrderService maintenanceWorkOrderService) {
        this.batteryService = batteryService;
        this.batteryPackService = batteryPackService;
        this.alertRecordService = alertRecordService;
        this.chargeDischargeRecordService = chargeDischargeRecordService;
        this.maintenanceWorkOrderService = maintenanceWorkOrderService;
    }

    public DashboardView getDashboardView() {
        List<Battery> batteries = batteryService.findAll(null);
        List<AlertRecord> alerts = alertRecordService.findAll(null);
        List<ChargeDischargeRecord> records = chargeDischargeRecordService.findAll(null);
        List<MaintenanceWorkOrder> orders = maintenanceWorkOrderService.findAll(null);

        BigDecimal avgSoc = avg(batteries.stream().map(Battery::getSoc).toList());
        BigDecimal avgSoh = avg(batteries.stream().map(Battery::getSoh).toList());

        return new DashboardView(
                batteryService.count(),
                batteryPackService.count(),
                alertRecordService.countUnhandled(),
                chargeDischargeRecordService.count(),
                maintenanceWorkOrderService.countPending(),
                avgSoc,
                avgSoh,
                alerts.stream().limit(5).toList(),
                records.stream().limit(5).toList(),
                orders.stream().limit(5).toList()
        );
    }

    private BigDecimal avg(List<BigDecimal> values) {
        List<BigDecimal> filtered = values.stream().filter(v -> v != null).toList();
        if (filtered.isEmpty()) {
            return BigDecimal.ZERO;
        }
        BigDecimal sum = filtered.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
        return sum.divide(BigDecimal.valueOf(filtered.size()), 2, RoundingMode.HALF_UP);
    }

    public record DashboardView(
            long batteryCount,
            long packCount,
            long unhandledAlertCount,
            long recordCount,
            long pendingOrderCount,
            BigDecimal avgSoc,
            BigDecimal avgSoh,
            List<AlertRecord> latestAlerts,
            List<ChargeDischargeRecord> latestRecords,
            List<MaintenanceWorkOrder> latestWorkOrders
    ) {}
}
