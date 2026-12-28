package dev.margbug.mydouyin.tv.ui.designsystem.miuix

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.margbug.mydouyin.tv.ui.designsystem.MyDouyinColorTokens
import dev.margbug.mydouyin.tv.ui.designsystem.MyDouyinColors

/**
 * MIUIX (Xiaomi HyperOS) design language for the MyDouyin phone build.
 *
 * The palettes follow the HyperOS / miuix color system (system blue `#3482FF`, white grouped
 * cards on a light grey window, pure-black OLED dark canvas, `#E94634` error red). The tokens are
 * expressed as [MyDouyinColorTokens] so every screen built on `PhonePrimitives` picks the MIUIX
 * palette up through [MyDouyinColors] without per-screen changes.
 */

/** HyperOS system accent blue — the default UI chrome accent (not the per-mode brand accent). */
object MiuixAccent {
    val blue = Color(0xFF3482FF)
    val blueDark = Color(0xFF277AF7)
    val blueContainer = Color(0xFF5D9BFF)
    val onBlue = Color.White
    fun of(dark: Boolean): Color = if (dark) blueDark else blue
}

/** MIUIX light palette: grouped white cards on the HyperOS light-grey window. */
val MiuixLightTokens = MyDouyinColorTokens(
    isDark = false,
    canvas = Color(0xFFF5F5F7),          // HyperOS 浅色窗口灰
    surface = Color(0xFFFFFFFF),          // 卡片白
    surfaceElevated = Color(0xFFF0F0F2),  // 次级填充（分段控件、开关关断轨道）
    surfacePopover = Color(0xFFFFFFFF),
    well = Color(0xFFE9E9EC),             // 输入槽 / 搜索槽灰
    textPrimary = Color(0xE6000000),      // MIUI 主文字（90% 黑）
    textSecondary = Color(0xB3000000),    // 70% 黑 · WCAG AA
    textTertiary = Color(0x94000000),     // 58% 黑 · WCAG AA
    hairline = Color(0x1F000000),         // 12% 分割线（MIUI 内嵌分隔线）
    hairlineStrong = Color(0x33000000),   // 20%
    positive = Color(0xFF34C759),         // MIUI 绿
    warning = Color(0xFFFF8800),          // MIUI 橙
    danger = Color(0xFFE94634),           // miuix error
    scoreGold = Color(0xFFFF9500),
    scrim = Color(0x66000000),
    dockSurface = Color(0xF2FFFFFF),      // HyperOS 悬浮胶囊（毛玻璃白）
    dockHighlight = Color(0x14000000),
    dockBorder = Color(0x1F000000),
    dockTopSpecular = Color(0xCCFFFFFF),
    headerFrosted = Color(0xE6F5F5F7),
    cardShadow = Color(0x1A000000),
)

/** MIUIX dark palette: pure-black OLED canvas with `#1C1C1E` grouped cards. */
val MiuixDarkTokens = MyDouyinColorTokens(
    isDark = true,
    canvas = Color(0xFF000000),           // HyperOS 深色 OLED 纯黑
    surface = Color(0xFF1C1C1E),          // 深色卡片
    surfaceElevated = Color(0xFF2C2C2E),
    surfacePopover = Color(0xFF242426),
    well = Color(0xFF141416),
    textPrimary = Color(0xF2FFFFFF),
    textSecondary = Color(0xA6FFFFFF),
    textTertiary = Color(0x8FFFFFFF),
    hairline = Color(0x1FFFFFFF),         // 12% 白分割线
    hairlineStrong = Color(0x33FFFFFF),
    positive = Color(0xFF30D158),
    warning = Color(0xFFFF9F0A),
    danger = Color(0xFFFF453A),
    scoreGold = Color(0xFFFBBF24),
    scrim = Color(0xA6000000),
    dockSurface = Color(0xCC1C1C1E),
    dockHighlight = Color(0x22FFFFFF),
    dockBorder = Color(0x2BFFFFFF),
    dockTopSpecular = Color(0x38FFFFFF),
    headerFrosted = Color(0xC9000000),
    cardShadow = Color.Transparent,
)

/** MIUIX 圆角 / 尺寸刻度：大圆角卡片、方形图标砖、56dp 顶栏。 */
object MiuixShape {
    /** 设置行图标砖（HyperOS 彩色圆角方砖）。 */
    val iconTile: Dp = 9.dp

    /** 弹窗与卡片按钮。 */
    val button: Dp = 12.dp

    /** 搜索槽。 */
    val search: Dp = 12.dp

    /** 小胶囊标签。 */
    val pill: Dp = 999.dp
}

object MiuixDimens {
    val topBarHeight = 56.dp
    val rowMinHeight = 52.dp
    val iconTileSize = 30.dp
    val iconTileGlyph = 17.dp
    val chevron = 14.dp
    val dividerIndent = 54.dp
}

/**
 * MIUIX 字阶（MiSans 风格）：粗标题 + 常规正文。字号沿用手机字阶以免破坏既有布局，
 * 字重与行高按 HyperOS 排版收紧。
 */
object MiuixType {
    val largeTitle = TextStyle(fontSize = 24.sp, lineHeight = 30.sp, fontWeight = FontWeight.Bold)
    val title = TextStyle(fontSize = 17.sp, lineHeight = 22.sp, fontWeight = FontWeight.SemiBold)
    val rowTitle = TextStyle(fontSize = 15.sp, lineHeight = 20.sp, fontWeight = FontWeight.Medium)
    val rowValue = TextStyle(fontSize = 13.5.sp, lineHeight = 18.sp, fontWeight = FontWeight.Normal)
    val rowSubtitle = TextStyle(fontSize = 12.sp, lineHeight = 16.sp, fontWeight = FontWeight.Normal)
    val groupHeader = TextStyle(fontSize = 13.sp, lineHeight = 17.sp, fontWeight = FontWeight.Medium)
}

/** 附加 MIUIX 角色（主色蓝等），与 [MyDouyinColorTokens] 并行提供。 */
@Immutable
data class MiuixExtraColors(
    val isDark: Boolean,
    val primary: Color,
    val onPrimary: Color,
    val primaryContainer: Color,
    val onBackgroundVariant: Color,
    val switchOffTrack: Color,
    val switchOffThumb: Color,
    val switchOnThumb: Color,
)

internal val MiuixLightExtra = MiuixExtraColors(
    isDark = false,
    primary = MiuixAccent.blue,
    onPrimary = MiuixAccent.onBlue,
    primaryContainer = MiuixAccent.blueContainer,
    onBackgroundVariant = Color(0xFF8C93B0),
    switchOffTrack = Color(0xFFF0F0F2),
    switchOffThumb = Color.White,
    switchOnThumb = Color.White,
)

internal val MiuixDarkExtra = MiuixExtraColors(
    isDark = true,
    primary = MiuixAccent.blueDark,
    onPrimary = MiuixAccent.onBlue,
    primaryContainer = Color(0xFF338FE4),
    onBackgroundVariant = Color(0xFF8C93B0),
    switchOffTrack = Color(0xFF48484A),
    switchOffThumb = Color(0xFFB8B8BB),
    switchOnThumb = Color.White,
)

val LocalMiuixColors = staticCompositionLocalOf { MiuixLightExtra }

object MiuixTheme {
    val colors: MiuixExtraColors
        @Composable @ReadOnlyComposable get() = LocalMiuixColors.current

    /** 提供与当前明暗匹配的 MIUIX 附加角色。 */
    @Composable
    fun Provide(dark: Boolean, content: @Composable () -> Unit) {
        androidx.compose.runtime.CompositionLocalProvider(
            LocalMiuixColors provides if (dark) MiuixDarkExtra else MiuixLightExtra,
            content = content,
        )
    }
}
