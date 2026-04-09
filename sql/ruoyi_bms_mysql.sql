CREATE DATABASE IF NOT EXISTS ruoyi_bms DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE ruoyi_bms;

DROP TABLE IF EXISTS bms_maintenance_work_order;
DROP TABLE IF EXISTS bms_charge_discharge_record;
DROP TABLE IF EXISTS bms_alert;
DROP TABLE IF EXISTS bms_battery_pack;
DROP TABLE IF EXISTS bms_battery;

CREATE TABLE bms_battery (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  battery_code VARCHAR(64) NOT NULL UNIQUE,
  model VARCHAR(128),
  manufacturer VARCHAR(128),
  chemistry_type VARCHAR(64),
  rated_capacity DECIMAL(10,2),
  nominal_voltage DECIMAL(10,2),
  cycle_count INT,
  soc DECIMAL(10,2),
  soh DECIMAL(10,2),
  status VARCHAR(32),
  install_date DATE,
  remark VARCHAR(255),
  create_time DATETIME,
  update_time DATETIME
);

CREATE TABLE bms_battery_pack (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  pack_code VARCHAR(64) NOT NULL UNIQUE,
  station_name VARCHAR(128),
  location VARCHAR(128),
  battery_count INT,
  pack_voltage DECIMAL(10,2),
  pack_current DECIMAL(10,2),
  temperature DECIMAL(10,2),
  soc DECIMAL(10,2),
  soh DECIMAL(10,2),
  run_status VARCHAR(32),
  last_sync_time DATETIME,
  create_time DATETIME,
  update_time DATETIME
);

CREATE TABLE bms_alert (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  alert_code VARCHAR(64) NOT NULL UNIQUE,
  alert_level VARCHAR(32),
  alert_type VARCHAR(64),
  source_code VARCHAR(64),
  description VARCHAR(500),
  handled TINYINT(1),
  handle_by VARCHAR(64),
  handle_time DATETIME,
  alert_time DATETIME,
  create_time DATETIME,
  update_time DATETIME
);

CREATE TABLE bms_charge_discharge_record (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  record_no VARCHAR(64) NOT NULL UNIQUE,
  battery_code VARCHAR(64),
  operation_type VARCHAR(32),
  start_time DATETIME,
  end_time DATETIME,
  avg_current DECIMAL(10,2),
  max_voltage DECIMAL(10,2),
  min_voltage DECIMAL(10,2),
  energy_kwh DECIMAL(10,2),
  operator_name VARCHAR(64),
  remark VARCHAR(255),
  create_time DATETIME,
  update_time DATETIME
);

CREATE TABLE bms_maintenance_work_order (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  work_order_no VARCHAR(64) NOT NULL UNIQUE,
  title VARCHAR(128),
  target_code VARCHAR(64),
  priority VARCHAR(32),
  status VARCHAR(32),
  assignee VARCHAR(64),
  plan_time DATETIME,
  finish_time DATETIME,
  description VARCHAR(500),
  create_time DATETIME,
  update_time DATETIME
);

INSERT INTO bms_battery (battery_code, model, manufacturer, chemistry_type, rated_capacity, nominal_voltage, cycle_count, soc, soh, status, install_date, remark, create_time, update_time)
VALUES
('BAT-2026-001', 'LF280K', '亿纬锂能', '磷酸铁锂', 280.00, 3.20, 1250, 86.20, 94.50, '在役', '2025-06-01', '储能项目 A 区', NOW(), NOW()),
('BAT-2026-002', 'LF280K', '亿纬锂能', '磷酸铁锂', 280.00, 3.20, 1173, 82.80, 93.10, '在役', '2025-08-01', '储能项目 A 区', NOW(), NOW()),
('BAT-2026-003', 'NCM-72Ah', '宁德时代', '三元锂', 72.00, 3.70, 680, 74.60, 90.80, '检修', '2024-12-01', '实验平台 1', NOW(), NOW()),
('BAT-2026-004', 'LFP-100Ah', '比亚迪', '磷酸铁锂', 100.00, 3.20, 322, 91.50, 97.20, '备用', '2026-01-15', '实验平台 2', NOW(), NOW());

INSERT INTO bms_battery_pack (pack_code, station_name, location, battery_count, pack_voltage, pack_current, temperature, soc, soh, run_status, last_sync_time, create_time, update_time)
VALUES
('PACK-A-01', '储能站 A', 'A 区机房', 16, 51.20, 12.30, 29.60, 85.70, 94.10, '运行中', NOW(), NOW(), NOW()),
('PACK-B-07', '储能站 B', 'B 区机房', 24, 76.80, -18.50, 31.80, 77.20, 91.30, '放电', NOW(), NOW(), NOW()),
('PACK-LAB-02', '实验室平台', '测试工位 2', 8, 25.60, 3.50, 27.20, 92.80, 96.50, '待机', NOW(), NOW(), NOW());

INSERT INTO bms_alert (alert_code, alert_level, alert_type, source_code, description, handled, handle_by, handle_time, alert_time, create_time, update_time)
VALUES
('ALT-202604-001', '高', '过温告警', 'PACK-B-07', '电池包温度超过阈值，请检查散热系统。', 0, NULL, NULL, NOW(), NOW(), NOW()),
('ALT-202604-002', '中', '通信异常', 'PACK-A-01', '采集模块短时掉线后恢复。', 1, 'admin', NOW(), DATE_SUB(NOW(), INTERVAL 2 HOUR), NOW(), NOW()),
('ALT-202604-003', '低', '均衡异常', 'BAT-2026-003', '单体压差短时偏高。', 0, NULL, NULL, DATE_SUB(NOW(), INTERVAL 6 HOUR), NOW(), NOW());

INSERT INTO bms_charge_discharge_record (record_no, battery_code, operation_type, start_time, end_time, avg_current, max_voltage, min_voltage, energy_kwh, operator_name, remark, create_time, update_time)
VALUES
('REC-202604-001', 'BAT-2026-001', '充电', DATE_SUB(NOW(), INTERVAL 2 DAY), DATE_SUB(NOW(), INTERVAL 2 DAY) + INTERVAL 3 HOUR, 8.60, 3.58, 3.21, 2.62, '张工', '标准补电流程', NOW(), NOW()),
('REC-202604-002', 'BAT-2026-003', '放电', DATE_SUB(NOW(), INTERVAL 1 DAY), DATE_SUB(NOW(), INTERVAL 1 DAY) + INTERVAL 2 HOUR, 12.40, 3.81, 3.12, 1.98, '李工', '参数辨识实验', NOW(), NOW()),
('REC-202604-003', 'BAT-2026-004', '充电', DATE_SUB(NOW(), INTERVAL 5 HOUR), DATE_SUB(NOW(), INTERVAL 2 HOUR), 6.20, 3.48, 3.18, 1.15, '王工', '维护充电', NOW(), NOW());

INSERT INTO bms_maintenance_work_order (work_order_no, title, target_code, priority, status, assignee, plan_time, finish_time, description, create_time, update_time)
VALUES
('WO-202604-001', 'PACK-B-07 散热巡检', 'PACK-B-07', '高', '待处理', '赵工', DATE_ADD(NOW(), INTERVAL 2 HOUR), NULL, '检查风扇和风道堵塞情况。', NOW(), NOW()),
('WO-202604-002', 'BAT-2026-003 欠压复核', 'BAT-2026-003', '中', '处理中', '李工', DATE_ADD(NOW(), INTERVAL 1 DAY), NULL, '复测开路电压与连接状态。', NOW(), NOW()),
('WO-202604-003', 'PACK-LAB-02 线束紧固', 'PACK-LAB-02', '低', '已完成', '周工', DATE_SUB(NOW(), INTERVAL 1 DAY), NOW(), '例行维护任务。', NOW(), NOW());
