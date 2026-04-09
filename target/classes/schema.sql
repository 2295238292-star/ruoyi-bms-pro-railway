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
  create_time TIMESTAMP,
  update_time TIMESTAMP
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
  last_sync_time TIMESTAMP,
  create_time TIMESTAMP,
  update_time TIMESTAMP
);

CREATE TABLE bms_alert (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  alert_code VARCHAR(64) NOT NULL UNIQUE,
  alert_level VARCHAR(32),
  alert_type VARCHAR(64),
  source_code VARCHAR(64),
  description VARCHAR(500),
  handled BOOLEAN,
  handle_by VARCHAR(64),
  handle_time TIMESTAMP,
  alert_time TIMESTAMP,
  create_time TIMESTAMP,
  update_time TIMESTAMP
);

CREATE TABLE bms_charge_discharge_record (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  record_no VARCHAR(64) NOT NULL UNIQUE,
  battery_code VARCHAR(64),
  operation_type VARCHAR(32),
  start_time TIMESTAMP,
  end_time TIMESTAMP,
  avg_current DECIMAL(10,2),
  max_voltage DECIMAL(10,2),
  min_voltage DECIMAL(10,2),
  energy_kwh DECIMAL(10,2),
  operator_name VARCHAR(64),
  remark VARCHAR(255),
  create_time TIMESTAMP,
  update_time TIMESTAMP
);

CREATE TABLE bms_maintenance_work_order (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  work_order_no VARCHAR(64) NOT NULL UNIQUE,
  title VARCHAR(128),
  target_code VARCHAR(64),
  priority VARCHAR(32),
  status VARCHAR(32),
  assignee VARCHAR(64),
  plan_time TIMESTAMP,
  finish_time TIMESTAMP,
  description VARCHAR(500),
  create_time TIMESTAMP,
  update_time TIMESTAMP
);
