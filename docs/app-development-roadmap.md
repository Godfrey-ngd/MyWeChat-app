# MyWeChat App 开发路线图

> 目标：构建一款与当前微服务后端能力（auth/user/chat/group/friend/moments/ws-gateway）相匹配的 Android 客户端，优先还原微信的核心体验。以下步骤按依赖顺序拆解，后续开发将严格按照这些阶段推进。

---

## 阶段 0：基线与环境
- 初始化 Compose + Material3 项目骨架，配置多模块（app/ui/data/domain）结构。
- 集成 Retrofit/OkHttp、Kotlinx Serialization、Room/Datastore、Koin/Hilt、Coil 等基础库。
- 配置 CI（Gradle lint + unit test）与调试用 `.env`/`BuildConfig` 注入（网关、WS 地址）。

## 阶段 1：账号体系与本地安全
- 搭建登录/注册/自动登录流程，对接 `@mywechat/auth-service` 的 `/auth/register`、`/auth/login`、`/auth/refresh`、`/auth/logout`。
- 建立 TokenRepository（安全存储 access/refresh token + sessionId + userId）并处理刷新逻辑。
- 实现启动页：检测本地 session -> silent refresh -> 跳转主界面或登录页。
- 增加设备 ID 上报（沿用 server `deviceId` 约定）。

## 阶段 2：全局导航框架
- 构建底部导航（微信、通讯录、发现、我）。
- 引入 `Navigation Compose` 管理多栈，支持深度链接（如 push 进入聊天）。
- 实现统一的 AppBar、浮动按钮、Loading/Error 组件。

## 阶段 3：用户资料页（"我"）
- 对接 `gateway /users/me`，完成基本信息展示及编辑（头像/昵称）。
- 加入 Avatar 上传占位（服务端暂无上传，先使用 URL 字段）。
- 配置设置页：退出登录、调试开关（日志、环境切换）。

## 阶段 4：好友系统 & 通讯录
- 同步 `friend-service` 能力：
  - 列表：`GET /friends`、`/blocks`。
  - 好友请求：创建、接受、拒绝、取消。
  - 拉黑 / 取消拉黑。
- UI：通讯录分组（A-Z）、新的朋友页、黑名单页。
- 与 `moments`、`chat` 模块共享 FriendRepository 数据源。

## 阶段 5：聊天（单聊）
- 列表：`GET /chats/conversations`，比照微信会话界面。
- 聊天详情：`POST /chats/messages`、`GET /chats/conversations/:id/messages`。
- 同步 WS 推送（`chat.message`），实现实时更新与通知。
- 输入体验：文本、emoji、长按操作（复制/删除 placeholder）。

## 阶段 6：群聊
- 群列表：`GET /groups`。
- 群详情：`GET /groups/:groupId`、成员列表、公告展示。
- 群管理：创建、邀请、踢人、退群、修改名称/公告。
- 群消息流：`POST/GET /groups/:groupId/messages` + `group.message` 推送。

## 阶段 7：发现-朋友圈（Moments）
- Feed：`GET /moments/feed`，实现上拉加载、文字/链接卡片。
- 动态发布：`POST /moments`（先文字，后续支持图片）。
- 点赞/取消：`POST/DELETE /moments/:id/likes`。
- 评论：`POST/GET /moments/:id/comments`，支持 @（后端扩展前先 UI 占位）。

## 阶段 8：实时连接 & 通知
- 封装 WebSocketManager，对接 `ws-gateway /ws`；自动重连、token 过期处理。
- 统一处理 `chat.message`、`group.message`、`friend.request` 等事件。
- 集成 Android push（FCM）占位，后端补齐前用于本地通知。

## 阶段 9：质量与性能
- 补充单元测试（ViewModel、Repository）、UI 测试（Compose）。
- 性能优化：DiffUtil/Compose LazyList key、图片缓存策略。
- 可观察性：Crashlytics/日志抽象（后续对接）。

## 阶段 10：发布准备
- 多环境配置（dev/stage/prod）。
- 签名、版本号策略、Play Console 清单。
- 编写用户指南与内测说明。

---

> 说明：每阶段输出对应的 UI/数据模块、接口联调、测试计划。若后端新增能力（如语音/文件/视频号），将基于此路线追加扩展阶段。