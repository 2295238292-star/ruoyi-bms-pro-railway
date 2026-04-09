INSERT INTO bms_battery (battery_code, model, manufacturer, chemistry_type, rated_capacity, nominal_voltage, cycle_count, soc, soh, status, install_date, remark, create_time, update_time)
VALUES
('BAT-2026-001', 'LF280K', '亿纬锂能', '磷酸铁锂', 280.00, 3.20, 1250, 86.20, 94.50, '在役', DATE '2025-06-01', '储能项目 A 区', TIMESTAMP '2026-04-07 09:00:00', TIMESTAMP '2026-04-07 09:00:00'),
('BAT-2026-002', 'LF280K', '亿纬锂能', '磷酸铁锂', 280.00, 3.20, 1173, 82.80, 93.10, '在役', DATE '2025-08-01', '储能项目 A 区', TIMESTAMP '2026-04-07 09:00:00', TIMESTAMP '2026-04-07 09:00:00'),
('BAT-2026-003', 'NCM-72Ah', '宁德时代', '三元锂', 72.00, 3.70, 680, 74.60, 90.80, '检修', DATE '2024-12-01', '实验平台 1', TIMESTAMP '2026-04-07 09:00:00', TIMESTAMP '2026-04-07 09:00:00'),
('BAT-2026-004', 'LFP-100Ah', '比亚迪', '磷酸铁锂', 100.00, 3.20, 322, 91.50, 97.20, '备用', DATE '2026-01-15', '实验平台 2', TIMESTAMP '2026-04-07 09:00:00', TIMESTAMP '2026-04-07 09:00:00');

INSERT INTO bms_battery_pack (pack_code, station_name, location, battery_count, pack_voltage, pack_current, temperature, soc, soh, run_status, last_sync_time, create_time, update_time)
VALUES
('PACK-A-01', '储能站 A', 'A 区机房', 16, 51.20, 12.30, 29.60, 85.70, 94.10, '运行中', TIMESTAMP '2026-04-07 10:10:00', TIMESTAMP '2026-04-07 09:00:00', TIMESTAMP '2026-04-07 09:00:00'),
('PACK-B-07', '储能站 B', 'B 区机房', 24, 76.80, -18.50, 31.80, 77.20, 91.30, '放电', TIMESTAMP '2026-04-07 10:12:00', TIMESTAMP '2026-04-07 09:00:00', TIMESTAMP '2026-04-07 09:00:00'),
('PACK-LAB-02', '实验室平台', '测试工位 2', 8, 25.60, 3.50, 27.20, 92.80, 96.50, '待机', TIMESTAMP '2026-04-07 10:08:00', TIMESTAMP '2026-04-07 09:00:00', TIMESTAMP '2026-04-07 09:00:00');

INSERT INTO bms_alert (alert_code, alert_level, alert_type, source_code, description, handled, handle_by, handle_time, alert_time, create_time, update_time)
VALUES
('ALT-202604-001', '高', '过温告警', 'PACK-B-07', '电池包温度超过阈值，请检查散热系统。', FALSE, NULL, NULL, TIMESTAMP '2026-04-07 09:50:00', TIMESTAMP '2026-04-07 09:50:00', TIMESTAMP '2026-04-07 09:50:00'),
('ALT-202604-002', '中', '通信异常', 'PACK-A-01', '采集模块短时掉线后恢复。', TRUE, 'admin', TIMESTAMP '2026-04-07 08:15:00', TIMESTAMP '2026-04-07 08:00:00', TIMESTAMP '2026-04-07 08:00:00', TIMESTAMP '2026-04-07 08:15:00'),
('ALT-202604-003', '低', '均衡异常', 'BAT-2026-003', '单体压差短时偏高。', FALSE, NULL, NULL, TIMESTAMP '2026-04-07 04:30:00', TIMESTAMP '2026-04-07 04:30:00', TIMESTAMP '2026-04-07 04:30:00');

INSERT INTO bms_charge_discharge_record (record_no, battery_code, operation_type, start_time, end_time, avg_current, max_voltage, min_voltage, energy_kwh, operator_name, remark, create_time, update_time)
VALUES
('REC-202604-001', 'BAT-2026-001', '充电', TIMESTAMP '2026-04-05 08:00:00', TIMESTAMP '2026-04-05 11:00:00', 8.60, 3.58, 3.21, 2.62, '张工', '标准补电流程', TIMESTAMP '2026-04-05 11:10:00', TIMESTAMP '2026-04-05 11:10:00'),
('REC-202604-002', 'BAT-2026-003', '放电', TIMESTAMP '2026-04-06 09:00:00', TIMESTAMP '2026-04-06 11:00:00', 12.40, 3.81, 3.12, 1.98, '李工', '参数辨识实验', TIMESTAMP '2026-04-06 11:10:00', TIMESTAMP '2026-04-06 11:10:00'),
('REC-202604-003', 'BAT-2026-004', '充电', TIMESTAMP '2026-04-07 05:00:00', TIMESTAMP '2026-04-07 08:00:00', 6.20, 3.48, 3.18, 1.15, '王工', '维护充电', TIMESTAMP '2026-04-07 08:10:00', TIMESTAMP '2026-04-07 08:10:00');

INSERT INTO bms_maintenance_work_order (work_order_no, title, target_code, priority, status, assignee, plan_time, finish_time, description, create_time, update_time)
VALUES
('WO-202604-001', 'PACK-B-07 散热巡检', 'PACK-B-07', '高', '待处理', '赵工', TIMESTAMP '2026-04-07 12:00:00', NULL, '检查风扇和风道堵塞情况。', TIMESTAMP '2026-04-07 09:00:00', TIMESTAMP '2026-04-07 09:00:00'),
('WO-202604-002', 'BAT-2026-003 欠压复核', 'BAT-2026-003', '中', '处理中', '李工', TIMESTAMP '2026-04-08 10:00:00', NULL, '复测开路电压与连接状态。', TIMESTAMP '2026-04-07 09:00:00', TIMESTAMP '2026-04-07 09:00:00'),
('WO-202604-003', 'PACK-LAB-02 线束紧固', 'PACK-LAB-02', '低', '已完成', '周工', TIMESTAMP '2026-04-06 13:00:00', TIMESTAMP '2026-04-06 16:00:00', '例行维护任务。', TIMESTAMP '2026-04-06 16:00:00', TIMESTAMP '2026-04-06 16:00:00');
