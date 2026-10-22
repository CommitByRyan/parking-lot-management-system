# 🅿️ 停车场管理系统 (Parking Lot Management System)

基于 JSP + Servlet + MySQL 的停车场管理系统，实现车辆进出管理、车位监控、收费结算等功能。

> 课程项目材料（项目汇报 PPT、分散考核报告）见 [ParkingWeb](../ParkingWeb) 仓库。

## 📋 项目简介

停车场管理系统面向校园与中小型停车场的日常运营，覆盖用户端（登录、出入口、车位可视化）与管理员端（车位、IC 卡、临时车辆、固定车主、角色、用户的增删改查与报表）。

## 👥 开发团队

| 成员 | 负责模块 |
| --- | --- |
| 杨添艺 | 项目架构、数据库设计、系统整合 |
| 师敬奇 | 用户端前端（登录界面、出入口界面、车位可视化） |
| 薄熙珍 | 管理员后台前端 |
| 张柏雅 | 停车场核心业务逻辑后端 |
| 王景雯 | 管理员功能后端 |
| 徐紫徽 | 测试与文档 |

## 🏗️ 技术栈

- **前端**：JSP / HTML / CSS / JavaScript
- **后端**：Java Servlet
- **数据库**：MySQL
- **服务器**：Tomcat 8.0
- **架构**：MVC

## 📂 项目结构

```
.
├─src
│  ├─DAL              # 数据访问层（Card / Fixed / Login / Role / Seat / Temp / User）
│  ├─DBUtil           # 数据库连接与工具（ConnectionFactory / CloseFactory / SQLUtil）
│  └─ServletHandle    # 请求处理（Servlet 控制器）
├─WebContent
│  ├─Admin            # 管理端页面
│  ├─Common           # 通用页面（改密 / 登出 / 个人信息）
│  ├─Images           # 静态图片
│  ├─META-INF
│  ├─Script           # JS（含 jQuery 1.10.1）
│  ├─Style            # CSS
│  └─WEB-INF/web.xml  # 部署描述符
├─.gitignore
├─LICENSE
└─README.md
```

## 🚀 快速开始

### 1. 配置数据库连接

数据库账号密码不随仓库分发，需自行创建配置文件：

```bash
cp src/DBUtil/db.properties.example src/DBUtil/db.properties
```

然后编辑 `src/DBUtil/db.properties`：

```properties
user=root
pwd=你的数据库密码
url=jdbc:mysql://localhost:3306/db_parking?autoReconnect=true&useUnicode=true&characterEncoding=utf8&serverTimezone=GMT%2B8
driver=com.mysql.cj.jdbc.Driver
```

> **驱动版本说明**：`com.mysql.cj.jdbc.Driver` 适用于 MySQL 8.x；若使用 MySQL 5.x，请改回 `com.mysql.jdbc.Driver`。
> `db.properties` 已加入 `.gitignore`，填好真实口令后不会被误提交。

### 2. 建库

在 MySQL 中创建 `db_parking` 库并建表。表结构共 7 张表：用户表、角色表、车位表、IC 卡表、临时车辆表、固定车主表、收费表。

> 建表脚本未随本仓库提供，请按上方表结构自行创建，或参考课程原始材料。

### 3. 导入并运行

1. 用 IDEA / Eclipse 导入本项目，将 `src` 设为源码目录、`WebContent` 设为 Web 根目录；
2. 配置 Tomcat 8.0 服务器；
3. 添加 MySQL JDBC 驱动到 `WEB-INF/lib`；
4. 启动并访问。

## 📊 功能模块

- ✅ 用户登录认证
- ✅ 车位信息可视化
- ✅ 车辆出入场管理
- ✅ IC 卡管理
- ✅ 临时车辆与固定车主管理
- ✅ 收费计算
- ✅ 角色权限管理
- ✅ 报表打印

## 🔐 安全说明

本项目为课程项目，以下几点请留意：

- 数据库口令通过本地 `db.properties` 提供，不进版本库；
- 部分数据访问层使用字符串拼接构造 SQL，**仅适用于教学演示**，实际项目请改用参数化查询（PreparedStatement）；
- 登录口令以明文存储于数据库，**仅适用于教学演示**。

## 📧 联系信息

课程项目 - 计算机与信息工程学院 - 软件工程(DNIIT方向)

## License

MIT
