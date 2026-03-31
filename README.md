# 停车场智能管理系统 (Parking Management System)

这是一个包含前端和后端的完整停车场管理系统。

## 项目结构

- `frontend/`: 基于 Vue.js 的前端界面
- `backend/`: 基于 Spring Boot 的 Java 后端
- `docs/`: (包含在根目录的文档文件)
    - [前端设计文档](前端设计文档.md)
    - [后端设计文档](后端设计文档.md)

## 主要功能

- 仪表盘统计
- 停车位地图
- 停车记录管理
- 会员管理
- 收银管理
- 财务报表
- 用户与权限管理

## 快速开始

### 后端
1. 确保已安装 JDK 8 和 Maven。
2. 运行 `backend/src/main/resources/init.sql` 初始化数据库。
3. 修改 `backend/src/main/resources/application.yml` 中的数据库配置。
4. 运行 `ParkingApplication.java`。

### 前端
1. 运行 `npm install`。
2. 运行 `npm run dev`。
