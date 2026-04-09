# 电池管理系统（若依风格 / Spring Boot）

> 一个适合 **大创中期审查、软著申请、课程设计和后续二次开发** 的电池管理系统源码工程。  
> 采用 **Spring Boot + Spring Security + Thymeleaf + JPA + H2/MySQL**，并参考若依后台管理框架的菜单化组织方式进行业务设计。

## 1. 项目亮点

- 真正可继续开发的 **Spring Boot 完整源码工程**
- 提供 **后台登录、首页总览、5 个业务模块、REST API**
- 提供 **H2 演示数据** 与 **MySQL 初始化脚本**
- 提供 **Windows 启动脚本**
- 提供 **软著材料提纲 / 中期审查讲稿 / 二次开发说明**
- 页面风格参考若依传统后台，便于你后续迁移到正式若依项目

## 2. 功能模块

1. 首页总览
   - 电池数量、电池包数量、未处理告警、今日充放电记录、待处理工单
   - 电池状态概览、最近告警、最近工单、最近记录

2. 电池台账管理
   - 编码、型号、厂家、化学体系、额定容量、标称电压
   - 循环次数、SOC、SOH、状态、安装日期、备注
   - 支持新增、编辑、删除、检索、JSON 接口

3. 电池包监控
   - 电池包编码、站点、位置、电压、电流、温度、SOC、SOH、运行状态
   - 支持新增、编辑、删除、检索、JSON 接口

4. 告警管理
   - 过压、欠压、过流、过温、通信异常等告警记录
   - 支持等级、来源、描述、处理人、处理状态、处理时间管理
   - 支持新增、编辑、删除、JSON 接口

5. 充放电记录管理
   - 充电/放电任务记录
   - 平均电流、最大/最小电压、能量、操作人、备注管理
   - 支持新增、编辑、删除、JSON 接口

6. 运维工单管理
   - 工单标题、优先级、状态、责任人、计划时间、完成时间
   - 支持新增、编辑、删除、JSON 接口

## 3. 技术栈

- JDK 17
- Spring Boot 3.3.x
- Spring Security
- Spring Data JPA
- Thymeleaf
- H2 / MySQL

## 4. 本地运行

### 4.1 直接演示版（H2）

```bash
mvn spring-boot:run
```

浏览器访问：

- 登录页：http://localhost:8080/login
- H2 控制台：http://localhost:8080/h2-console

默认账号：

- 用户名：`admin`
- 密码：`admin123`

### 4.2 Windows 一键启动

双击：

```text
scripts/start-dev.bat
```

### 4.3 MySQL 部署

1. 创建数据库 `ruoyi_bms`
2. 执行 `sql/ruoyi_bms_mysql.sql`
3. 将 `src/main/resources/application.yml` 中数据源切换为 MySQL
4. 重新启动项目

## 5. 目录结构

```text
ruoyi-bms-pro
├─ src/main/java/com/ruoyi/bms
│  ├─ common
│  ├─ config
│  ├─ controller
│  ├─ entity
│  ├─ repository
│  └─ service
├─ src/main/resources
│  ├─ static
│  ├─ templates
│  ├─ application.yml
│  ├─ schema.sql
│  └─ data.sql
├─ sql
├─ docs
└─ scripts
```

## 6. 适合你拿去讲的项目定位

你可以在中期审查时这样介绍：

> 本系统基于 Spring Boot 开发，参考若依后台管理框架的菜单式管理与模块化思想，实现了电池台账、运行监控、告警管理、充放电记录、运维工单等核心业务功能，并为后续接入电池 SOC/SOH 估算、参数辨识和健康诊断算法预留了接口，具备较强的扩展性和工程化基础。

## 7. 后续升级建议

- 将当前业务模块迁移到正式 **RuoYi / RuoYi-Vue / RuoYi-Vue3**
- 接入你后续的 **OCV-SOC、参数辨识、状态估算** 算法接口
- 接入 Excel 导入导出、用户角色权限、日志审计、图表报表
- 接入设备实时采集或 MQTT/HTTP 数据上报
