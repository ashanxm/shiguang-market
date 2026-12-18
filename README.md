# 拾光集市 —— 运行说明

Java Web 课程设计项目，技术路线：**JSP + Servlet + JavaBean + MySQL**，B/S 结构。
与课程设计报告的附录 A~F 完全对应（六张表、七大模块、下单事务状态流转、18 条测试用例）。

## 一、目录结构

```
secondhand/
├── sql/secondhand.sql              建库建表 + 测试数据（一次导入即可）
├── src/com/secondhand/
│   ├── bean/      (6个)            JavaBean 实体类：User/Category/Goods/Orders/Favorites/Messages
│   ├── dao/       (6个)            数据访问层：增删改查、分页检索、下单事务
│   ├── servlet/   (20个)           控制器：登录、发布、检索、收藏留言、下单、后台统计
│   ├── filter/    (1个)            中文编码过滤器
│   └── util/      (3个)            DBUtil / Page 分页 / UploadUtil 图片上传
├── WebContent/
│   ├── *.jsp      (13个)           首页/详情/登录/注册/发布/订单/收藏/后台等页面
│   ├── css/                        style.css 样式 + default.svg 占位图
│   ├── upload/                     图片上传目录（运行时自动写入）
│   └── WEB-INF/
│       ├── web.xml                 编码过滤器、欢迎页、错误页、会话超时
│       └── lib/                    mysql-connector-j、jstl、servlet-api
└── README.md
```

同级交付目录还包含：

```
output/javaweb-course-design-20261209/
├── tomcat9/apache-tomcat-9.0.125/    免安装 Tomcat 9 + 启动/停止脚本
├── figures/                          报告配图 9 张
├── stage3/                           六份 Word 合订本
└── project/secondhand/               本工程源码
```

## 二、环境要求（与报告附录 D 一致）

| 软件 | 版本 | 说明 |
|---|---|---|
| JDK | **8 ~ 21** | 源码按 Java 8 语法编写，class 目标版本 52；本机 JDK 21 实测通过 |
| Tomcat | **9.0.125**（已随工程附带） | javax.servlet 包名，与代码一致；独立端口 8081 |
| MySQL | 8.4（本机已初始化） | 数据目录 `output/javaweb-course-design-20261209/mysql-data`，root 密码 `123456` |
| Eclipse | IDE for Java EE | 或 IntelliJ IDEA |
| 浏览器 | Chrome / Edge | 任意现代浏览器 |

> **重要 —— Tomcat 版本**：本项目使用 `javax.servlet.*`（对应 Tomcat 9）。
> 如果你电脑上是 **Tomcat 10/11**（用 `jakarta.servlet.*`），直接部署会报 `ClassNotFoundException`。
> 解决办法见本文第五节。

## 三、部署步骤

> **前置：先启动 MySQL。** 本机 MySQL 8.4 已初始化到
> `output/javaweb-course-design-20261209/mysql-data`，root 密码为 `123456`。
> 双击同级目录下的 `start-mysql.bat` 启动（黑窗口保持打开），停止用 `stop-mysql.bat`。
> 确认 3306 端口已监听后，再执行下面的建库脚本。换电脑使用时需用当地的 MySQL 重新初始化。

### 1. 导入数据库

用 MySQL 命令行或图形化工具（Navicat / MySQL Workbench）执行：

```bash
mysql -u root -p < sql/secondhand.sql
```

该脚本会：创建 `secondhand` 数据库 → 建 6 张表 → 插入测试数据（5 个分类、5 个用户、8 件商品、若干收藏留言和 1 笔成交订单）。

### 2. 修改数据库密码

打开 `src/com/secondhand/util/DBUtil.java`，第 15 行：

```java
private static final String PASS = "123456";   // 改成你本机 MySQL 密码
```

### 3. 启动随附的 Tomcat 9（推荐，免安装）

工程包同级已附带免安装版 Tomcat 9.0.125，路径：

```
output/javaweb-course-design-20261209/tomcat9/
```

直接双击该目录下的批处理脚本：

| 脚本 | 作用 |
|---|---|
| `start-tomcat9.bat` | 启动 Tomcat 9，HTTP 端口 **8081** |
| `stop-tomcat9.bat` | 停止 Tomcat 9 |
| `version-tomcat9.bat` | 查看版本（应显示 Apache Tomcat/9.0.125） |

启动后访问：

```
http://localhost:8081/secondhand/index.jsp
```

说明：脚本已显式设置 `CATALINA_HOME` / `CATALINA_BASE` 指向随附的 Tomcat 9，
不会被系统环境变量里已有的 Tomcat 10.1（`D:\apache-tomcat-10.1.61`）劫持。
端口已错开：HTTP 8081、Server 8006、AJP 8010（AJP 默认注释，未启用）。
工程已经部署在 `webapps/secondhand`。

### 4. 导入 Eclipse 并运行（可选）

1. Eclipse → `File` → `Import` → `General` → `Existing Projects into Workspace`
2. 选择本项目目录 `secondhand`
3. 确认项目是 **Dynamic Web Project**（`Project` → `Properties` → `Project Facets` 勾选 Dynamic Web Module 4.0 和 Java）
4.  Eclipse 中添加 Tomcat 9 服务器，把项目 `Add and Remove` 部署上去
5. 启动 Tomcat，浏览器访问：

```
http://localhost:8080/secondhand/index.jsp
```

### 5. 测试账号

| 学号 | 密码 | 角色 |
|---|---|---|
| 20250001 | 123456 | 学生（发布者） |
| 20250002 | 123456 | 学生（买家） |
| admin | 123456 | 管理员 |

## 四、功能清单（对应测试用例 T01~T18）

- **游客**：浏览在售商品、按分类/关键词检索、查看商品详情与留言
- **学生**：注册登录、发布商品（含图片上传）、修改/下架自己的商品、收藏/取消收藏、留言、买家下单、查看我的订单
- **卖家**：确认/取消订单（事务保证订单与商品状态一致）、回复留言
- **管理员**：后台统计（各分类在售数量、累计成交额、热门排行）、审核上下架、分类维护、用户管理

## 五、Tomcat 10/11 兼容方案（重要）

本机若只有 Tomcat 10.1（如 `D:\apache-tomcat-10.1.61`），需要把 `javax.servlet` 改成 `jakarta.servlet`。
在项目根目录执行下面一条命令即可批量替换所有 Java 源码：

```bash
# Linux / Git Bash
find src -name "*.java" -exec sed -i 's/javax\.servlet/jakarta.servlet/g' {} +

# Windows PowerShell
Get-ChildItem src -Recurse -Filter *.java | ForEach-Object {
  (Get-Content $_.FullName -Raw) -replace 'javax\.servlet','jakarta.servlet' | Set-Content $_.FullName -Encoding UTF8
}
```

同时把 `WEB-INF/lib/javax.servlet-api-4.0.1.jar` 删掉（Tomcat 10 自带 jakarta API）。
JSP 中的 JSTL 标签 URI 也要改（jstl 1.2 在 Tomcat 10 下不兼容，建议换 JSTL 3.0 并改 URI 为 `jakarta.tags.core`）。

> 课程作业最省事的做法：**用随附的 Tomcat 9**，无需任何改动。工程包同级目录
> `output/javaweb-course-design-20261209/tomcat9/` 已包含免安装版 Tomcat 9.0.125。

## 六、常见问题

- **中文乱码**：已配置 EncodingFilter，若仍乱码检查数据库/表的字符集是否为 utf8mb4。
- **图片上传失败**：确认 `WebContent/upload` 目录存在且有写权限；单张图片不超过 2MB。
- **下单失败**：下单有三重校验——物品须为"在售"、不能买自己的物品、状态流转用事务；失败时页面会提示原因。
- **404 错误**：检查访问路径是否带了项目名 `/secondhand`，确认 Tomcat 已部署项目。
- **依赖缺失**：`WEB-INF/lib/` 已包含全部 jar；若用 IDE 报 servlet 类找不到，把 `javax.servlet-api-4.0.1.jar` 加入 Build Path。

## 七、与课程设计报告的对应关系

| 报告章节 | 对应实现 |
|---|---|
| 附录 A E-R 图 | 6 张表 + 主外键（sql/secondhand.sql） |
| 附录 B 数据流图 / 数据字典 | DAO 层各 find/add/update 方法 |
| 附录 C 模块结构图 / 下单流程图 | servlet/ 下 20 个控制器 + OrderDao.createOrder 事务 |
| 附录 D 关键代码 | DBUtil、Goods JavaBean、GoodsAddServlet、createOrder、FavoriteDao、模糊检索、JSP+EL |
| 附录 E 测试用例 T01~T18 | 全部功能已实现，可逐项验证 |
| 附录 F AI 使用情况 | 报告已如实说明 |

## 八、编译状态

- 全部 36 个 Java 源文件已用 `javac --release 8` 实际编译通过（JDK 21 编译器 + servlet-api 4.0.1 + mysql-connector 8.0.33），生成 36 个 class 文件，主版本号 **52**，兼容 Java 8 及以上。
- 随附 Tomcat 9.0.125 已完成部署并冒烟测试：Tomcat 根页、`/secondhand/css/style.css`、`login.jsp`、`index.jsp`、`register.jsp` 均返回 **HTTP 200**。
- 已修复 JSP 静态包含时 JSTL `c` 前缀声明顺序问题（11 个页面补充了 taglib 声明）。
- 已修复直接打开 `publish.jsp` / `index.jsp` 时所属分类为空的问题：页面内调用 `CategoryDao.findAll()` 加载分类，发布页 5 个分类选项实测可见。
- 已修复页脚中文乱码：`footer.jsp` 补充 `pageEncoding="utf-8"` 声明，所有页面页脚正常显示中文。
- 已修复 MySQL 8 保留字问题：`Goods.condition` 字段在 SQL 与 DAO 中改为反引号 `` `condition` ``。
- 本机 MySQL 8.4 已初始化并导入 `sql/secondhand.sql`（5 用户、8 商品、5 分类、1 订单）。
- 端到端实测通过：新用户注册返回 302 跳转到 `login.jsp?registered=1`，示例账号 `20250001/123456` 登录返回 302 跳转到 `index.jsp`。

## 九、UI/UX 设计说明

界面采用本地设计引擎 `ui-ux-pro-max` 的方法论推导，设计决策可解释、可复现：

- **产品类型**：引擎 BM25 匹配为 E-commerce（置信分 9.009）。
- **界面风格**：Card-Based 卡片式布局（引擎对该类型的首推），首页商品由表格改为 image-top 卡片网格，配 hover 抬升与图片缩放。
- **配色**（`css/style.css` 中的 CSS 变量 token）：主色青绿 `#0B7A66`（循环/环保语义），价格强调暖橙 `#C05621`，页面浅底 `#F5F8F7`。经 WCAG 计算，正文对比度 13.75:1、主色 5.26:1、价格色 4.57:1，均达到 WCAG AA（正文 ≥ 4.5:1）。
- **字体**：使用系统中文字体栈，规避外部字体加载导致的性能与布局偏移问题。
- **可访问性**：所有交互元素有可见文字/aria-label，焦点有可见轮廓，不单靠颜色表意；支持移动端响应式（320px → 桌面，窄屏侧栏转横排、卡片两列）。
- **已规避反模式**：cluttered grid、hidden price、slow images（图片 `loading="lazy"`）。
- 二轮打磨：顶栏 logo 换为购物袋徽章（inline SVG，暖橙渐变呼应价格色）；"你好，用户"问候改为带头像点的胶囊徽章，与导航链接明显区分；补齐登录/注册页导航高亮；直接访问 `index.jsp` 时亦加载第一页在售商品（注意 JSP 中不可声明与隐含对象同名的局部变量 `page`）。
- 已修复后台 `GoodsDao.findHot` 的 SQL 缺 JOIN：原 SQL 未 `LEFT JOIN Users` 导致结果集缺 `sellerName` 列而抛异常、热门物品统计为空；补 JOIN 后后台热门排行正常（8 件，iPhone 11 手机以 356 浏览量居首）。

> 说明：上述为本地方法论推导的设计起点，非审美终审；如需正式可用性验收，应结合真机与 WCAG 工具复核。
