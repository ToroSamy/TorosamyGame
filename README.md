# TorosamyGame

为两名玩家提供 1v1 小游戏的 Paper 插件，包含猜拳、钓鱼比赛与打雪仗，支持请求确认、超时取消和可配置的胜负指令。

## 功能特性

- 猜拳：双方通过 GUI 选择石头/布/剪刀并确认，双方确认或倒计时结束后判定胜负
- 钓鱼比赛：限时内钓到鱼计分，结束时按比分执行胜/负/平局指令
- 打雪仗：限时内用雪球击中对方计分，结束时按比分执行胜/负/平局指令
- 统一的请求流程：发送、接受、拒绝、取消，超时自动取消，消息带可点击按钮
- 比赛过程中通过 ActionBar 实时显示剩余时间与本方得分
- 结果通过 TorosamyCore 脚本指令执行，可按需发放奖励或广播

## 环境要求

| 项目 | 要求 |
| --- | --- |
| 服务端 | Paper（使用 `paper-api`，`plugin.yml` 中 `api-version` 为 1.13） |
| 前置插件 | TorosamyCore（必需） |
| Java | 25（父 POM `maven.compiler.release` 设置） |

## 安装

1. 将 `TorosamyCore` 与本插件 `TorosamyGame.jar` 放入服务端 `plugins/` 目录。
2. 启动服务器，插件会在 `plugins/TorosamyGame/` 下生成 `config.yml` 与 `lang.yml`。
3. 按需修改比赛时长、请求有效期与胜负指令，执行 `/game reload` 重载。

## 指令

| 指令 | 说明 | 所需权限 |
| --- | --- | --- |
| `/game rps send <玩家>` | 向玩家发起猜拳请求 | `torosamygame.rps.use` |
| `/game rps accept` | 接受收到的猜拳请求并打开 GUI | `torosamygame.rps.use` |
| `/game rps deny` | 拒绝收到的猜拳请求 | `torosamygame.rps.use` |
| `/game rps cancel` | 取消自己发出的猜拳请求 | `torosamygame.rps.use` |
| `/game fish send <玩家>` | 向玩家发起钓鱼比赛请求 | `torosamygame.fish.use` |
| `/game fish accept` | 接受钓鱼比赛请求并开始比赛 | `torosamygame.fish.use` |
| `/game fish deny` | 拒绝钓鱼比赛请求 | `torosamygame.fish.use` |
| `/game fish cancel` | 取消自己发出的钓鱼比赛请求 | `torosamygame.fish.use` |
| `/game snow send <玩家>` | 向玩家发起打雪仗请求 | `torosamygame.snow.use` |
| `/game snow accept` | 接受打雪仗请求并开始比赛 | `torosamygame.snow.use` |
| `/game snow deny` | 拒绝打雪仗请求 | `torosamygame.snow.use` |
| `/game snow cancel` | 取消自己发出的打雪仗请求 | `torosamygame.snow.use` |
| `/game reload` | 重载配置文件 | `torosamygame.admin` |
| `/game test` | 调试：输出手中物品的名称、Lore、PDC 等物品信息 | `torosamygame.admin` |

## 权限

插件未在 `plugin.yml` 中声明权限节点，下表默认值均为「未声明」，请通过服务端权限插件或 OP 分配。

| 权限节点 | 说明 | 默认 |
| --- | --- | --- |
| `torosamygame.rps.use` | 使用猜拳相关指令 | 未声明 |
| `torosamygame.fish.use` | 使用钓鱼比赛相关指令 | 未声明 |
| `torosamygame.snow.use` | 使用打雪仗相关指令 | 未声明 |
| `torosamygame.admin` | 使用 `/game reload` 与 `/game test` | 未声明 |

## 配置文件

插件运行后会在 `plugins/TorosamyGame/` 生成以下文件：

- `config.yml`：三种游戏的请求有效期、比赛时长与结果指令
- `lang.yml`：请求提示、GUI 标题与物品名称等文本

`config.yml` 主要配置项（三种游戏结构相同）：

```yaml
rps-request-auto-cancel-second: 30   # 请求自动取消时间（秒）
rps-game-finish-second: 5            # 猜拳倒计时（秒）
rps-tie-commands:
  - "[message] &b[服务器娘]&a平局"
rps-win-commands:
  - "[message] &b[服务器娘]&a你赢了"
rps-lose-commands:
  - "[message] &b[服务器娘]&a你输了"

fish-request-auto-cancel-second: 30
fish-game-finish-second: 60          # 钓鱼比赛时长（秒）
fish-tie-commands:
  - "[message] &b[服务器娘]&a平局"
fish-win-commands:
  - "[message] &b[服务器娘]&a你赢了"
fish-lose-commands:
  - "[message] &b[服务器娘]&a你输了"

snow-request-auto-cancel-second: 30
snow-game-finish-second: 60          # 打雪仗时长（秒）
snow-tie-commands:
  - "[message] &b[服务器娘]&a平局"
snow-win-commands:
  - "[message] &b[服务器娘]&a你赢了"
snow-lose-commands:
  - "[message] &b[服务器娘]&a你输了"
```

`*-tie-commands`、`*-win-commands`、`*-lose-commands` 由 TorosamyCore 脚本执行，可使用 `[message]` 等脚本标签。

## 常见问题

**Q：如何修改比赛时长或请求有效期？**
修改 `config.yml` 中对应的 `*-game-finish-second`、`*-request-auto-cancel-second`，然后执行 `/game reload`。

**Q：比赛结束后如何给赢家奖励？**
在 `*-win-commands` 中添加 TorosamyCore 脚本指令，例如 `"[message] &a恭喜获胜"`；也可使用 TorosamyCore 支持的其他脚本标签（如 `[console]`）。

**Q：为什么发送请求没有反应？**
发送者与接收者不能是同一人；若双方已有进行中的同类游戏或同一类请求，请求会失败或被拒绝。

**Q：猜拳时关闭界面会怎样？**
任意一方关闭 GUI 会直接取消本局，双方都会收到提示。

**Q：`/game test` 有什么用？**
用于调试，读取手中物品的名称、Lore、附魔与 PersistentDataContainer 等信息并输出到聊天栏。
