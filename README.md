# MyDouyin MIUIX 手机版

> 本项目 **fork 自 [margbug01/MyDouyin](https://github.com/margbug01/MyDouyin)** —— 一个开源的原生十合一视频、直播、小说与有声书多端客户端（macOS / Windows / Linux / Android / Android TV / iOS / Docker Web）。
> 感谢原作者的开源工作！功能、模式与详细文档请以[原项目](https://github.com/margbug01/MyDouyin)为准，本仓库仅做**安卓手机版的 UI 与形态改造**。原项目采用 [Apache-2.0](https://github.com/margbug01/MyDouyin/blob/main/LICENSE) 协议。

## 简单介绍

在原项目安卓端（`tv/android`，单代码库同时承载 TV 与手机 UI）的基础上：

- 把界面风格改造为 **MIUIX（Xiaomi HyperOS）**；
- 把 TV 版转换为**手机版**（手机启动器、触屏优先、手机命名）。

下载见 [Releases](../../releases)，改造细节见 [MIUIX-手机版改造说明.md](MIUIX-手机版改造说明.md)。

## 手机版修改内容

### 一、UI 风格 MIUIX（HyperOS）化

| 类别 | 内容 |
| --- | --- |
| 全局色板 | 新增 `ui/designsystem/miuix/MiuixTheme.kt`：浅色窗口灰 `#F5F5F7` + 白卡片 / 深色 OLED 纯黑 + `#1C1C1E` 卡片，系统蓝 `#3482FF`，错误红 `#E94634`；原 Porcelain/Black Hole 色板保留为别名，全 App 一键换装 |
| 圆角与字阶 | HyperOS 大圆角（卡片 16dp / 分组 18dp / 面板 28dp）、MiSans 风格字阶、56dp 顶栏 / 52dp 行高 |
| MIUIX 组件 | 新增 `ui/designsystem/miuix/MiuixComponents.kt`：HyperOS 图标砖（`MiuixIconTile`）、MIUIX 顶栏（`MiuixTopAppBar`）、超级箭头行（`MiuixSuperArrow`） |
| 基础组件 | `PhonePrimitives` MIUIX 化：无边框卡片 + 柔和投影、灰色实心圆按钮、HyperOS 开关（46×28 白色滑块）、灰底搜索槽 + 聚焦蓝环、浮起分段控件、大圆角底部面板 |
| 设置页 | 图标砖设置行、SuperArrow 行规格（16dp 内边距 / 52dp 行高 / 14dp 雪佛龙）、二级页统一 MIUIX 顶栏 |

### 二、TV 版 → 手机版

| 类别 | 内容 |
| --- | --- |
| 启动器 | 移除全部 TV 桌面（LEANBACK）入口与 TV banner；`android.hardware.touchscreen` 设为必需 |
| 界面模式 | 默认恒为触屏 UI；TV 界面仅在「设置 › 界面模式」显式选择 **TV 遥控模式** 时启用 |
| 命名 | 应用名 `MyDouyin`（原 `MyDouyin TV`）；主题 `Theme.MyDouyinPhone`；版本号后缀 `-phone` |
| 测试 | 受影响单测同步适配（启动器入口等 10 用例全绿） |

## 构建

```bash
cd tv/android
# 可选：先产出 Go 核心（scripts/build-android-tv-core.sh，需 Go + Android NDK）
./gradlew :app:assembleRelease   # 需要 keystore.properties（gitignore，自备签名）
```

## 免责声明

本仓库为个人开源改造，与抖音、字节跳动、小米 / HyperOS 等均无官方关联。所有数据仅存于本地，请仅使用个人账号并遵守对应平台条款。原项目的完整免责声明与使用约束继续适用。

**注意**：本仓库 Release 的 APK 使用独立发布密钥签名（`CN=MyDouyin Phone`），与原项目签名不同，不能覆盖安装官方版（需先卸载）。
