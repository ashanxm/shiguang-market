-- ============================================================
-- 拾光集市 数据库脚本
-- 对应附录A E-R图、附录C 数据库设计
-- MySQL 8.0 / 字符集 utf8mb4
-- ============================================================

DROP DATABASE IF EXISTS secondhand;
CREATE DATABASE secondhand DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE secondhand;

-- 1. 用户表
CREATE TABLE Users (
    sno          VARCHAR(20)  NOT NULL COMMENT '学号，主键',
    name         VARCHAR(30)  NOT NULL COMMENT '姓名',
    password     VARCHAR(50)  NOT NULL COMMENT '密码',
    phone        VARCHAR(20)           COMMENT '电话',
    college      VARCHAR(50)           COMMENT '学院',
    role         VARCHAR(10)  NOT NULL DEFAULT '学生' COMMENT '角色：学生/管理员',
    credit       INT          NOT NULL DEFAULT 100 COMMENT '信用分',
    regTime      DATETIME     NOT NULL DEFAULT NOW() COMMENT '注册时间',
    PRIMARY KEY (sno)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 2. 分类表
CREATE TABLE Categories (
    cateId       INT          NOT NULL AUTO_INCREMENT COMMENT '分类编号，主键',
    cateName     VARCHAR(30)  NOT NULL COMMENT '分类名称',
    parentId     INT          DEFAULT 0 COMMENT '上级分类，0表示顶级',
    sortNo       INT          DEFAULT 0 COMMENT '排序号',
    PRIMARY KEY (cateId)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 3. 商品表
CREATE TABLE Goods (
    goodsId      INT          NOT NULL AUTO_INCREMENT COMMENT '商品编号，主键',
    name         VARCHAR(100) NOT NULL COMMENT '物品名称',
    cateId       INT          NOT NULL COMMENT '分类编号，外键',
    description  VARCHAR(500)          COMMENT '描述',
    price        DECIMAL(10,2) NOT NULL COMMENT '价格',
    oldPrice     DECIMAL(10,2)         COMMENT '原价',
    `condition`  VARCHAR(20)           COMMENT '成色',
    image        VARCHAR(200)          COMMENT '图片路径',
    status       VARCHAR(10)  NOT NULL DEFAULT '在售' COMMENT '状态：在售/待确认/已售/下架',
    seller       VARCHAR(20)  NOT NULL COMMENT '发布人学号，外键',
    pubTime      DATETIME     NOT NULL DEFAULT NOW() COMMENT '发布时间',
    viewCount    INT          DEFAULT 0 COMMENT '浏览量',
    PRIMARY KEY (goodsId),
    KEY idx_cate (cateId),
    KEY idx_status (status),
    KEY idx_seller (seller),
    CONSTRAINT fk_goods_cate FOREIGN KEY (cateId) REFERENCES Categories(cateId),
    CONSTRAINT fk_goods_seller FOREIGN KEY (seller) REFERENCES Users(sno)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 4. 订单表
CREATE TABLE Orders (
    orderId      INT          NOT NULL AUTO_INCREMENT COMMENT '订单编号，主键',
    goodsId      INT          NOT NULL COMMENT '商品编号，外键',
    buyer        VARCHAR(20)  NOT NULL COMMENT '买家学号，外键',
    dealPrice    DECIMAL(10,2) NOT NULL COMMENT '成交价',
    orderTime    DATETIME     NOT NULL DEFAULT NOW() COMMENT '下单时间',
    status       VARCHAR(10)  NOT NULL DEFAULT '待确认' COMMENT '状态：待确认/已成交/已取消',
    tradeType    VARCHAR(20)  DEFAULT '线下面交' COMMENT '交易方式',
    PRIMARY KEY (orderId),
    KEY idx_goods (goodsId),
    KEY idx_buyer (buyer),
    CONSTRAINT fk_order_goods FOREIGN KEY (goodsId) REFERENCES Goods(goodsId),
    CONSTRAINT fk_order_buyer FOREIGN KEY (buyer) REFERENCES Users(sno)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 5. 收藏表（M:N联系转换）
CREATE TABLE Favorites (
    favId        INT          NOT NULL AUTO_INCREMENT COMMENT '收藏编号，主键',
    sno          VARCHAR(20)  NOT NULL COMMENT '学号，外键',
    goodsId      INT          NOT NULL COMMENT '商品编号，外键',
    favTime      DATETIME     NOT NULL DEFAULT NOW() COMMENT '收藏时间',
    PRIMARY KEY (favId),
    UNIQUE KEY uk_sno_goods (sno, goodsId),
    CONSTRAINT fk_fav_user FOREIGN KEY (sno) REFERENCES Users(sno) ON DELETE CASCADE,
    CONSTRAINT fk_fav_goods FOREIGN KEY (goodsId) REFERENCES Goods(goodsId) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 6. 留言表（M:N联系转换）
CREATE TABLE Messages (
    msgId        INT          NOT NULL AUTO_INCREMENT COMMENT '留言编号，主键',
    sno          VARCHAR(20)  NOT NULL COMMENT '留言人学号，外键',
    goodsId      INT          NOT NULL COMMENT '商品编号，外键',
    content      VARCHAR(500) NOT NULL COMMENT '内容',
    msgTime      DATETIME     NOT NULL DEFAULT NOW() COMMENT '留言时间',
    reply        VARCHAR(500)          COMMENT '回复内容',
    PRIMARY KEY (msgId),
    KEY idx_goods (goodsId),
    CONSTRAINT fk_msg_user FOREIGN KEY (sno) REFERENCES Users(sno),
    CONSTRAINT fk_msg_goods FOREIGN KEY (goodsId) REFERENCES Goods(goodsId) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================================
-- 初始化测试数据
-- ============================================================

-- 分类
INSERT INTO Categories(cateName, parentId, sortNo) VALUES
('教材书籍', 0, 1), ('数码电子', 0, 2), ('生活用品', 0, 3),
('文体用品', 0, 4), ('交通工具', 0, 5);

-- 用户（密码均为 123456）
INSERT INTO Users(sno, name, password, phone, college, role, credit) VALUES
('20250001', '张三', '123456', '13800000001', '计算机学院', '学生', 100),
('20250002', '李四', '123456', '13800000002', '计算机学院', '学生', 95),
('20250003', '王五', '123456', '13800000003', '管理学院', '学生', 98),
('20250004', '赵六', '123456', '13800000004', '人工智能与计算机学院', '学生', 92),
('admin',    '管理员', '123456', '13800000000', '人工智能与计算机学院', '管理员', 100);

-- 商品（图片路径留空，使用默认占位图）
INSERT INTO Goods(name, cateId, description, price, oldPrice, `condition`, image, status, seller, pubTime, viewCount) VALUES
('高等数学（第七版）', 1, '同济大学版，上下册，笔记较多但无破损', 25.00, 58.00, '九成新', '', '在售', '20250001', '2026-09-01 10:00:00', 120),
('线性代数教材', 1, '同济第六版，几乎全新', 18.00, 35.00, '九成新', '', '在售', '20250002', '2026-09-02 14:30:00', 88),
('iPhone 11 手机', 2, '国行 128G，电池健康 85%，无拆修', 1200.00, 3999.00, '八成新', '', '在售', '20250003', '2026-09-03 09:15:00', 356),
('机械键盘', 2, '樱桃轴，87 键，手感很好', 180.00, 499.00, '九成新', '', '在售', '20250004', '2026-09-04 16:20:00', 210),
('护眼台灯', 3, 'LED 可调光，宿舍用', 30.00, 99.00, '九成新', '', '在售', '20250001', '2026-09-05 11:00:00', 65),
('篮球', 4, '斯伯丁 7 号球，打 outdoor 有点磨', 45.00, 199.00, '七成新', '', '在售', '20250002', '2026-09-06 15:40:00', 47),
('变速自行车', 5, '捷安特，骑了两年，车况良好', 380.00, 1599.00, '八成新', '', '在售', '20250003', '2026-09-07 08:30:00', 198),
('Java核心技术 卷I', 1, '第 10 版，课程教材', 40.00, 99.00, '八成新', '', '已售', '20250004', '2026-08-20 13:00:00', 156);

-- 收藏
INSERT INTO Favorites(sno, goodsId, favTime) VALUES
('20250002', 1, '2026-09-08 10:20:00'),
('20250003', 1, '2026-09-08 11:05:00'),
('20250004', 3, '2026-09-09 09:30:00'),
('20250001', 4, '2026-09-09 14:15:00');

-- 留言
INSERT INTO Messages(sno, goodsId, content, msgTime, reply) VALUES
('20250002', 3, '这个手机还有保修吗？', '2026-09-08 10:20:00', '还有三个月保修。'),
('20250004', 1, '上下册都齐吗？', '2026-09-08 15:10:00', NULL),
('20250001', 6, '篮球还在吗？', '2026-09-09 08:40:00', '在的，可当面看球。');

-- 订单
INSERT INTO Orders(goodsId, buyer, dealPrice, orderTime, status, tradeType) VALUES
(8, '20250001', 40.00, '2026-08-22 10:00:00', '已成交', '线下面交');
UPDATE Goods SET status='已售' WHERE goodsId=8;

-- 验证
SELECT 'Users' AS tbl, COUNT(*) AS cnt FROM Users
UNION ALL SELECT 'Categories', COUNT(*) FROM Categories
UNION ALL SELECT 'Goods', COUNT(*) FROM Goods
UNION ALL SELECT 'Orders', COUNT(*) FROM Orders
UNION ALL SELECT 'Favorites', COUNT(*) FROM Favorites
UNION ALL SELECT 'Messages', COUNT(*) FROM Messages;
