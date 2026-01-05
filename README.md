# 🅿️ 停车场管理系统 (Parking Lot Management System)

## 📋 项目简介
基于JSP+Servlet+MySQL开发的停车场管理系统，实现车辆进出管理、车位监控、收费结算等功能。

## 👥 开发团队
- 杨添艺：项目架构、数据库设计、系统整合
- 师敬奇：用户端前端开发（登录界面、出入口界面、车位可视化）
- 薄熙珍：管理员后台前端开发
- 张柏雅：停车场核心业务逻辑后端
- 王景雯：管理员功能后端开发
- 徐紫徽：测试与文档

## 🏗️ 技术栈
- **前端**: JSP, HTML, CSS, JavaScript
- **后端**: Java Servlet
- **数据库**: MySQL
- **服务器**: Tomcat 8.0
- **架构**: MVC模式

## 📂 项目结构

D:.
├─.idea
│  ├─inspectionProfiles
│  └─libraries
├─Group5-240706-鏉ㄦ坊鑹_IDEA婧愮爜
│  └─Parking
│      ├─.idea
│      │  ├─artifacts
│      │  └─libraries
│      ├─build
│      │  └─classes
│      │      ├─DAL
│      │      ├─DBUtil
│      │      └─ServletHandle
│      ├─classes
│      │  └─artifacts
│      │      └─Parking_Web_exploded
│      │          ├─Admin
│      │          ├─Common
│      │          ├─Images
│      │          ├─lib_20250722_164352
│      │          ├─META-INF
│      │          ├─Script
│      │          ├─Style
│      │          └─WEB-INF
│      │              └─lib
│      ├─lib
│      ├─out
│      │  └─artifacts
│      │      └─Parking_Web_exploded
│      │          ├─Admin
│      │          ├─Common
│      │          ├─Images
│      │          ├─META-INF
│      │          ├─Script
│      │          ├─Style
│      │          └─WEB-INF
│      ├─src
│      │  ├─DAL
│      │  ├─DBUtil
│      │  └─ServletHandle
│      └─WebContent
│          ├─Admin
│          ├─Common
│          ├─Images
│          ├─META-INF
│          ├─Script
│          ├─Style
│          └─WEB-INF
│              └─lib
└─Group5-240706-鏉ㄦ坊鑹_MySQL浠ｇ爜



## 🚀 快速开始
1. 导入项目到IDEA/Eclipse
2. 配置Tomcat 8.0服务器
3. 导入`database.sql`到MySQL
4. 修改数据库连接配置
5. 运行项目

## 📊 功能模块
- ✅ 用户登录认证
- ✅ 车位信息可视化
- ✅ 车辆出入场管理
- ✅ IC卡管理
- ✅ 收费计算
- ✅ 报表打印

## 📝 数据库设计
包含7张表：用户表、角色表、车位表、IC卡表、临时车辆表、固定车主表、收费表。

## 📧 联系信息
课程项目 - 计算机与信息工程学院 - 软件工程(DNIIT方向)