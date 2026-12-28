# MyDouyin 安卓 TV 版 → MIUIX 风格手机版 改造说明

> 基于 <https://github.com/margbug01/MyDouyin>（克隆于 2026-12-28）中的安卓端工程
> `tv/android`（单代码库同时承载 TV 与手机 UI）完成的改造。改造后工程位于
> `MyDouyin-miuix-phone/`（或应用 `mydouyin-miuix-phone.patch`）。

---

## 一、改造目标

1. **UI 布局与视觉改为 MIUIX（Xiaomi HyperOS）风格**；
2. **由 TV 版转换为手机版**：手机启动器入口、触屏 UI 优先、手机品牌命名。

## 二、MIUIX 设计系统（新增）

### 1. `ui/designsystem/miuix/MiuixTheme.kt`（新文件）

- **`MiuixLightTokens` / `MiuixDarkTokens`**：以 `MyDouyinColorTokens` 表达的 HyperOS 色板
  （色值参照 miuix 开源色卡与 HyperOS 规范）：
  - 浅色：窗口灰 `#F5F5F7` + 白色分组卡片，文字 90%/70%/58% 黑，分割线 12% 黑，
    系统绿 `#34C759`、橙 `#FF8800`、错误红 `#E94634`（miuix error）；
  - 深色：OLED 纯黑画布 + `#1C1C1E` 卡片，`#2C2C2E` 次级面；
  - 悬浮胶囊 / 顶栏毛玻璃角色同步换成 HyperOS 白玻璃 / 黑玻璃。
- **`MiuixAccent`**：HyperOS 系统蓝 `#3482FF`（深色 `#277AF7`），用于 UI 通用色（图标砖、
  焦点环等）；各内容平台的品牌强调色（抖音红、B 站粉…）仍走既有 `modeAccentFor` 双色。
- **`MiuixShape` / `MiuixDimens` / `MiuixType`**：MIUIX 圆角、56dp 顶栏、52dp 行高、
  30dp 图标砖、MiSans 风格字阶。
- **`MiuixExtraColors` + `LocalMiuixColors`**：开关滑块等 MIUIX 专属角色，由
  `MyDouyinTvTheme` 按明暗注入（`TvTheme.kt`）。

### 2. `ui/designsystem/miuix/MiuixComponents.kt`（新文件）

- **`MiuixIconTile`**：HyperOS 设置行图标砖（30dp 圆角方砖 + 17dp 主色字形，可选实色砖）。
- **`MiuixTopAppBar`**：MIUIX 顶栏（56dp、居中 17sp SemiBold 标题、裸雪佛龙返回、右侧动作区）。
- **`MiuixRowLabel` / `MiuixSuperArrow`**：MIUIX「超级箭头」设置行（图标砖 + 标题/副标题 +
  值 + 雪佛龙），供设置页与后续页面复用。

### 3. 全局 token 切换（一处改动，全 App 生效）

`ui/designsystem/MyDouyinTokens.kt`：

- `PorcelainLightTokens` / `BlackHoleDarkTokens` 改为指向 MIUIX 色板的别名——所有 160+ 个
  Kotlin UI 文件经由 `MyDouyinColors.current` 自动获得 MIUIX 配色，无需逐屏修改；
- **`MyDouyinRadius`**：卡片 14→16dp、分组 16→18dp、底部面板 24→28dp、控件 12→14dp、
  缩略图 10→12dp（HyperOS 大圆角）。

## 三、UI 布局 / 组件改造（MIUIX 化）

### `ui/designsystem/PhonePrimitives.kt`（手机端基础组件层，全部页面共用）

| 组件 | 改造 |
| --- | --- |
| `PhoneCard` | 去掉发丝描边，改为 **无边框卡片 + 浅色柔和投影**（MIUIX 卡片形态），圆角走 token |
| `PhoneIconButton` | 描边圆形按钮 → **灰色实心圆按钮**（`surfaceElevated` 底、无描边） |
| `PhoneSwitch` | iOS 风格 50×30 → **HyperOS 开关**：46×28 胶囊、常尺寸 22dp 白色滑块、无描边、开关动画 160ms |
| `PhoneSearchBar` | 描边搜索框 → **MIUIX 搜索槽**：灰底无描边，聚焦时 2dp 主色（蓝）焦点环 |
| `PhoneSegmentedControl` | 选中段加 **2dp 投影浮起的白色胶囊**（HyperOS 分段控件形态） |
| `PhoneBottomSheet` | 去掉面板描边，28dp 大圆角顶（token 驱动） |

### `ui/phone/PhoneSettingsSubpages.kt`（设置页组件）

- `SettingsIcon` → **MIUIX 图标砖**（调用 `MiuixIconTile`）；
- `SettingsValueRow` / `SettingsSwitchRow` → MIUIX 行规格：16dp 横向内边距、52dp 最小行高、
  15sp Medium 标题 / 12sp 副标题 / 13.5sp 值、14dp 雪佛龙（即 SuperArrow 形态）；
- `SettingsSubpageHeader` → **`MiuixTopAppBar`**（所有二级设置页统一 MIUIX 顶栏）。

### `ui/phone/PhoneSettingsScreen.kt`

- 设置主页副标题改为「MyDouyin · MIUIX 手机版」（分组卡片、行组件均由上述组件渲染，
  自动获得 MIUIX 外观）。

> 其余页面（首页信息流、搜索、详情、播放器、阅读器、平板侧栏等）通过 token 层自动获得
> MIUIX 配色与大圆角；布局骨架保持原样以避免破坏既有的手势/播放布局。

## 四、TV 版 → 手机版转换

| 项 | 改动 |
| --- | --- |
| **启动器入口** | `AndroidManifest.xml` 移除全部 `LEANBACK_LAUNCHER`（TV 桌面）入口与 `tv_banner*` 横幅；移除 `android.software.leanback` 声明；`android.hardware.touchscreen` 改为 `required="true"`（Play 侧不再分发给无触屏 TV 设备） |
| **界面模式** | `AppActivity.isTv` 改为 **仅当「设置 › 界面模式」显式选择 TV 遥控模式时才进入 TV UI**；「自动适配」不再在 leanback 设备上自动升到 TV 界面（手机版恒为触屏 UI，TV 界面保留为可选项） |
| **命名** | `app_name`：`MyDouyin TV` → `MyDouyin`；主题 `Theme.MyDouyinTV` → `Theme.MyDouyinPhone`；版本号后缀 `-tv` → `-phone`（`app/build.gradle.kts`） |
| **测试同步** | `AppIcon1650Test` 适配仅存手机启动器入口（`entries()` 只查询 `CATEGORY_LAUNCHER`）；其余测试（含 8 个通过 `FEATURE_LEANBACK` 模拟电视的用例）不受影响——VM 层 `InterfaceMode` 默认值保持 `AUTO` 未动 |

## 五、构建

```bash
cd MyDouyin-miuix-phone/tv/android
# 可选：先按 scripts/build-android-tv-core.sh 编出 Go 核心 .so（无 .so 仅影响运行，不影响编译）
./gradlew :app:assembleDebug          # 或 assembleRelease（需 keystore.properties）
```

- 工具链：Gradle 9.9.2（wrapper 自带）+ AGP 9.5.3 + Kotlin 2.4.21，需 JDK 17+（建议 21）与
  Android SDK（compileSdk 37）。
- 手机版 APK 产物命名：`mydouyin-tv-…` 分包脚本产出物不变，`versionName` 为 `x.y.z-phone`。

## 六、验证状态

- 所有改动文件通过结构/语法自检（括号平衡、引用一致性人工复查）；
- `./gradlew :app:compileDebugKotlin` 全量编译验证：见同目录 `BUILD-VERIFY.md`（如缺失表示
  当次环境未能完成编译验证，请在本地执行上述命令）；
- 视觉效果需在真机/模拟器对照 HyperOS 检查微调（色值、间距均为规范近似值）。

## 七、遗留与建议

1. 阅读器纸色（暖纸/护眼/黑洞）与影院深色（`CinemaColors`）为内容场景专用色，保持原样；
2. 如需彻底锁定 TV 界面（隐藏「界面模式」入口），可删 `InterfaceMode.TV` 分支并移除
   `Panes.kt` / `PhoneSettingsSubpages.kt` 中对应入口；
3. miuix 官方 Compose 库（`top.yukonga.miuix`）可作为后续替换自研组件的参考实现。
