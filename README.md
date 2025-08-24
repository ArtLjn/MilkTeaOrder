# 🧋 奶茶店在线点单系统

<p align="center">
  <img src="static/image.png" alt="Logo" width="200"/>
</p>

<p align="center">
  <a href="#"><img src="https://img.shields.io/badge/version-1.0.0-blue.svg" alt="Version"></a>
  <a href="#"><img src="https://img.shields.io/badge/license-MIT-green.svg" alt="License"></a>
  <a href="#"><img src="https://img.shields.io/badge/build-passing-brightgreen.svg" alt="Build Status"></a>
  <a href="#"><img src="https://img.shields.io/badge/Spring Boot-2.7.0-green.svg" alt="Spring Boot"></a>
  <a href="#"><img src="https://img.shields.io/badge/Vue.js-2.6.14-green.svg" alt="Vue.js"></a>
</p>

## 🎯 项目简介

这是一个完整的奶茶店在线点单系统，采用前后端分离架构，支持用户在线点单和管理员后台管理。系统包含用户端小程序、管理后台和后台服务三个部分，提供完整的奶茶点单解决方案。

### ✨ 核心功能

#### 🛍️ 用户端功能
- 📱 微信小程序/移动端适配
- 🧋 商品浏览与分类展示
- 🛒 购物车管理
- 📋 订单创建与跟踪
- 👤 用户注册登录
- 📍 收货地址管理
- 💳 在线支付集成

#### 🎛️ 管理端功能
- 📊 数据统计与报表
- 🧋 商品管理（增删改查）
- 📦 订单管理
- 👥 用户管理
- 📱 轮播图管理
- 📊 销售数据分析

## 🏗️ 系统架构

### 技术栈

| 层级 | 技术 | 版本 | 说明 |
|---|---|---|---|
| 后端 | Spring Boot | 2.7.0 | Java Web框架 |
| 数据库 | MySQL | 8.0 | 关系型数据库 |
| 数据访问 | MyBatis | 2.2.2 | ORM框架 |
| 安全 | JWT | 0.11.5 | 身份认证 |
| 前端用户端 | UniApp | - | 跨平台小程序框架 |
| 前端管理端 | Vue.js | 2.6.14 | 渐进式JavaScript框架 |
| UI组件库 | Element UI | 2.15.14 | Vue组件库 |
| 容器化 | Docker | - | 容器化部署 |

### 项目结构

```
tea/
├── milk-tea-order-backend/    # 后端服务 (Spring Boot)
├── milk-tea-order-ui/       # 用户端前端 (UniApp)
├── milk-tea-order-admin/    # 管理端前端 (Vue.js)
├── docker/                  # Docker配置
├── sql/                     # 数据库脚本
├── static/                  # 静态资源
└── docker-compose.yml       # Docker编排
```



## 📊 数据库设计

### 核心表结构

- `user` - 用户表
- `product` - 商品表
- `category` - 分类表
- `orders` - 订单表
- `order_detail` - 订单详情表
- `shopping_cart` - 购物车表
- `address` - 地址表
- `banner` - 轮播图表

## 软件截图
<table>
    <tr>
        <td><img src="static/image copy.png" width="400"/></td>
        <td><img src="static/image copy 9.png" width="400"/></td>
    </tr>
    <tr>
        <td><img src="static/image copy 10.png" width="400"/></td>
        <td><img src="static/image copy 2.png" width="400"/></td>
    </tr>
    <tr>
        <td><img src="static/image copy 3.png" width="400" /></td>
        <td><img src="static/image copy 5.png" width="400"/></td>
    </tr>
    <tr>
        <td><img src="static/image copy 6.png" width="400"/></td>
        <td><img src="static/image copy 7.png" width="400"/></td>
    </tr>
</table>


## 🔧 开发指南

### 后端API文档

启动项目后访问：http://localhost:8080/doc.html (Knife4j文档)

### 目录结构说明

```
milk-tea-order-backend/
├── src/main/java/org/practice/milkteaorderbackend/
│   ├── config/          # 配置类
│   ├── controller/      # 控制器
│   ├── dto/            # 数据传输对象
│   ├── entity/         # 实体类
│   ├── interceptor/    # 拦截器
│   ├── mapper/         # MyBatis映射
│   ├── service/        # 业务逻辑
│   └── utils/          # 工具类
```

### 代码规范

- 遵循阿里巴巴Java开发规范
- RESTful API设计规范
- 统一返回结果封装
- 异常统一处理





## 📄 许可证

本项目采用 MIT 许可证 - 查看 [LICENSE](LICENSE) 文件了解详情。

## 🙏 致谢

- Spring Boot 团队提供的优秀框架
- Element UI 提供的精美组件
- 所有为本项目做出贡献的开发者



<p align="center">
  <b>☕ 如果这个项目对你有帮助，请给个Star ⭐</b>
</p>