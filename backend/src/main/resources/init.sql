-- 创建数据库
CREATE DATABASE IF NOT EXISTS parking DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE parking;

-- 用户表
CREATE TABLE IF NOT EXISTS sys_user (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    phone VARCHAR(20),
    email VARCHAR(50),
    status INT DEFAULT 1 COMMENT '1: 启用, 0: 禁用',
    role_id BIGINT,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 角色表
CREATE TABLE IF NOT EXISTS sys_role (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    role_name VARCHAR(50) NOT NULL UNIQUE,
    description VARCHAR(200),
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 菜单表
CREATE TABLE IF NOT EXISTS sys_menu (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    menu_name VARCHAR(50) NOT NULL,
    path VARCHAR(100),
    icon VARCHAR(50),
    parent_id BIGINT DEFAULT 0,
    sort INT DEFAULT 0,
    is_show INT DEFAULT 1 COMMENT '1: 显示, 0: 隐藏',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 角色菜单关联表
CREATE TABLE IF NOT EXISTS sys_role_menu (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    role_id BIGINT NOT NULL,
    menu_id BIGINT NOT NULL,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY uk_role_menu (role_id, menu_id)
);

-- 业务数据表
CREATE TABLE IF NOT EXISTS biz_data (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    data_name VARCHAR(100) NOT NULL,
    data_content TEXT,
    create_user_id BIGINT,
    status INT DEFAULT 1 COMMENT '1: 正常, 0: 禁用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 初始化数据
-- 角色数据
INSERT INTO sys_role (role_name, description) VALUES
('admin', '管理员'),
('user', '普通用户');

-- 菜单数据
INSERT INTO sys_menu (menu_name, path, icon, parent_id) VALUES
('仪表盘', '/dashboard', 'dashboard', 0),
('停车场地图', '/parking-map', 'map', 0),
('收费管理', '/cashier', 'cash', 0),
('停车记录', '/parking-records', 'record', 0),
('会员管理', '/members', 'member', 0),
('报表统计', '/reports', 'chart', 0),
('系统管理', '/system', 'settings', 0),
('用户管理', '/system/users', 'user', 7),
('角色管理', '/system/roles', 'role', 7),
('菜单管理', '/system/menus', 'menu', 7);

-- 角色菜单关联数据
-- 管理员角色拥有所有菜单
INSERT INTO sys_role_menu (role_id, menu_id) VALUES
(1, 1), (1, 2), (1, 3), (1, 4), (1, 5), (1, 6), (1, 7), (1, 8), (1, 9), (1, 10);

-- 普通用户角色拥有部分菜单
INSERT INTO sys_role_menu (role_id, menu_id) VALUES
(2, 1), (2, 2), (2, 3), (2, 4), (2, 5), (2, 6);

-- 初始用户数据
INSERT INTO sys_user (username, password, phone, email, status, role_id) VALUES
('admin', '$2a$10$EixZaYVK1fsbw1ZfbX3OXePaWxn96p36WQoeG6Lruj3vjPGga31lW', '13800138000', 'admin@example.com', 1, 1),
('user', '$2a$10$EixZaYVK1fsbw1ZfbX3OXePaWxn96p36WQoeG6Lruj3vjPGga31lW', '13900139000', 'user@example.com', 1, 2);

-- 初始业务数据
INSERT INTO biz_data (data_name, data_content, create_user_id) VALUES
('停车场基本信息', '停车场名称: 智慧停车场\n总车位: 200\n地址: 北京市朝阳区建国路88号', 1),
('收费标准', '临停: 10元/小时\n月卡: 500元/月\n季卡: 1200元/季\n年卡: 4000元/年', 1);
