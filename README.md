# 风景图片分享小程序（含模拟登录与管理员）

这是一个给新手准备的完整练习项目，你可以学到：

- 小程序端：底部导航、发布风景图片+文字、查看分享列表
- 权限流程：模拟登录（user/admin）+ 管理员删除内容
- 后端：Spring Boot 接口（登录、上传、发帖、列表、删除）
- 数据库：MySQL 5.7 存储用户和分享记录

## 项目结构

- `pages/`：小程序页面代码
- `backend/`：Java 后端项目
- `backend/sql/init.sql`：MySQL 初始化脚本

## 1) 先启动后端

### 1.1 创建数据库和表

在 MySQL 5.7 执行：

```sql
source 你的项目路径/backend/sql/init.sql;
```

也可以直接复制 `init.sql` 内容执行。

### 1.2 修改数据库账号密码

打开 `backend/src/main/resources/application.yml`，修改：

- `spring.datasource.username`
- `spring.datasource.password`

### 1.3 启动 Spring Boot

在 `backend` 目录执行（推荐）：

```bash
mvn -DskipTests package
java -jar target/scenic-share-backend-0.0.1-SNAPSHOT.jar
```

后端默认地址是 `http://127.0.0.1:8080`。

## 2) 再启动小程序

1. 打开微信开发者工具
2. 点击「导入项目」
3. 选择项目目录：`小程序练习`
4. 点击「编译」

## 3) 功能测试流程

1. 底部切换到「我的」，先模拟登录（可选 user 或 admin）
2. 切到「发布」，填写标题、介绍并上传图片
3. 发布成功后回到首页查看内容
4. 若用 admin 登录，首页会出现“删除”按钮，可测试管理员能力

## 4) 常见问题

- 发布时报“请先启动后端”：
  - 检查后端是否已启动
  - 检查 `app.js` 里的 `baseUrl`
- 发布时报“请先到我的页面登录”：
  - 先在「我的」页面做模拟登录
- 图片显示不出来：
  - 检查后端 `app.public-base-url` 是否可访问
  - 检查后端 `uploads` 目录是否有文件
- 数据库报错：
  - 确认你是 MySQL 5.7
  - 确认 `application.yml` 账号密码正确

## 5) 上传到 GitHub

```bash
git init
git add .
git commit -m "feat: 风景图片分享小程序（含Spring Boot后端）"
git branch -M main
git remote add origin 你的仓库地址.git
git push -u origin main
```
