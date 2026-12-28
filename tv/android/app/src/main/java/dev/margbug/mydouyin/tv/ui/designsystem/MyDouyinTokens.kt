package dev.margbug.mydouyin.tv.ui.designsystem

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.margbug.mydouyin.tv.core.Mode
import dev.margbug.mydouyin.tv.core.ModeInfo
import dev.margbug.mydouyin.tv.ui.designsystem.miuix.MiuixDarkTokens
import dev.margbug.mydouyin.tv.ui.designsystem.miuix.MiuixLightTokens
import dev.margbug.mydouyin.tv.ui.theme.parseHex

/**
 * Unified MyDouyin design system tokens shared across Android Phone, Tablet, and Android TV.
 *
 * MIUIX restyle: the Light/Dark palettes now carry the Xiaomi HyperOS (MIUIX) color system —
 * see `ui/designsystem/miuix/MiuixTheme.kt`. The historical Porcelain / Black Hole names stay as
 * aliases so every screen picks the MIUIX palette up through [MyDouyinColors] unchanged. Ink
 * roles keep their WCAG-AA contrast and the dual accents stay contrast-safe.
 */
@Immutable
data class MyDouyinColorTokens(
    val isDark: Boolean,
    val canvas: Color,
    val surface: Color,
    val surfaceElevated: Color,
    val surfacePopover: Color,
    val well: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val textTertiary: Color,
    val hairline: Color,
    val hairlineStrong: Color,
    val positive: Color,
    val warning: Color,
    val danger: Color,
    val scoreGold: Color,
    val scrim: Color,
    val dockSurface: Color,
    val dockHighlight: Color,
    val dockBorder: Color,
    val dockTopSpecular: Color,
    val headerFrosted: Color,
    val cardShadow: Color,
)

val PorcelainLightTokens = MiuixLightTokens

val BlackHoleDarkTokens = MiuixDarkTokens

/** Always-dark cinema surface tokens for Media Detail & Video Players. */
object CinemaColors {
    val stage = Color(0xFF000000)
    val panel = Color(0xFF0B0C10)
    val surface = Color(0xFF15161C)
    val elevated = Color(0xFF1F2028)
    val textPrimary = Color(0xF0FFFFFF)
    val textSecondary = Color(0xA6FFFFFF)
    val hairline = Color(0x20FFFFFF)
}

/** 4dp spacing grid shared across Phone, Tablet, and future TV. */
object MyDouyinSpace {
    val xs = 4.dp
    val sm = 8.dp
    val md = 12.dp
    val lg = 16.dp
    val xl = 20.dp
    val xxl = 24.dp
    val section = 32.dp
}

/**
 * Phone type scale from ios/MyDouyin/DesignSystem/Theme.swift `Theme.Font`. Phone screens use
 * this instead of the 10-foot TV typography that `androidx.tv.material3.Text` inherits.
 */
object PhoneTypography {
    val pageTitle = TextStyle(fontSize = 26.sp, lineHeight = 32.sp, fontWeight = FontWeight.SemiBold)
    val sheetTitle = TextStyle(fontSize = 20.sp, lineHeight = 26.sp, fontWeight = FontWeight.Bold)
    val sectionTitle = TextStyle(fontSize = 18.sp, lineHeight = 24.sp, fontWeight = FontWeight.SemiBold)
    val cardTitleCompact = TextStyle(fontSize = 14.sp, lineHeight = 19.sp, fontWeight = FontWeight.Medium)
    val body = TextStyle(fontSize = 15.sp, lineHeight = 21.sp)
    val label = TextStyle(fontSize = 14.sp, lineHeight = 18.sp, fontWeight = FontWeight.Medium)
    val caption = TextStyle(fontSize = 13.sp, lineHeight = 18.sp)
    val meta = TextStyle(fontSize = 12.sp, lineHeight = 16.sp)
    val badge = TextStyle(fontSize = 11.sp, lineHeight = 14.sp, fontWeight = FontWeight.SemiBold)
    val dockLabel = TextStyle(fontSize = 10.5.sp, lineHeight = 12.sp, fontWeight = FontWeight.Medium)

    /** iOS `tabularMeta`: digits keep one width so countdowns and progress do not jitter. */
    fun tabularMeta(size: TextUnit = 12.sp, weight: FontWeight = FontWeight.Medium) =
        TextStyle(fontSize = size, lineHeight = size * 1.3f, fontWeight = weight, fontFeatureSettings = "tnum")
}

/** MIUIX radius scale: HyperOS large-radius grouped cards, 16–20dp groups, 28dp sheets. */
object MyDouyinRadius {
    val badge = 6.dp
    val tile = 12.dp
    val control = 14.dp
    val card = 16.dp
    val group = 18.dp
    val sheet = 28.dp
    val dock = 31.dp
}

/** Independent 3-theme reader paper palette (decoupled from global Light/Dark). */
enum class ReaderPaperTheme(
    val id: String,
    val label: String,
    val isDarkPaper: Boolean,
    val background: Color,
    val surface: Color,
    val ink: Color,
    val inkDim: Color,
    val notice: Color,
) {
    WARM_PAPER(
        id = "warm",
        label = "暖纸",
        isDarkPaper = false,
        background = Color(0xFFF7F4EC),
        surface = Color(0xFFEDE8DC),
        ink = Color(0xFF22201B),
        inkDim = Color(0xFF6B6559),
        notice = Color(0xFFB45309),
    ),
    SAGE_EYE(
        id = "sage",
        label = "护眼",
        isDarkPaper = false,
        background = Color(0xFFE7EFE6),
        surface = Color(0xFFDAE5D8),
        ink = Color(0xFF1C271F),
        inkDim = Color(0xFF556659),
        notice = Color(0xFF15803D),
    ),
    OLED_INK(
        id = "oled",
        label = "黑洞",
        isDarkPaper = true,
        background = Color(0xFF12110E),
        surface = Color(0xFF1E1C17),
        ink = Color(0xFFD9D3C3),
        inkDim = Color(0xFF8A8577),
        notice = Color(0xFFE0A050),
    );

    companion object {
        fun fromId(id: String?): ReaderPaperTheme? =
            entries.firstOrNull { it.id.equals(id, ignoreCase = true) }

        fun defaultForAppDark(appDark: Boolean): ReaderPaperTheme =
            if (appDark) OLED_INK else WARM_PAPER
    }
}

/** Contrast-safe dual Light/Dark per-mode accents matching ios/MyDouyin/DesignSystem/Theme.swift. */
@Immutable
data class ModeAccentPair(
    val light: Color,
    val dark: Color,
    val onLightFill: Color = Color.White,
    val onDarkFill: Color = Color.White,
) {
    fun accent(darkTheme: Boolean): Color = if (darkTheme) dark else light
    fun onFill(darkTheme: Boolean): Color = if (darkTheme) onDarkFill else onLightFill
}

private val BuiltInModeAccents: Map<String, ModeAccentPair> = mapOf(
    Mode.DOUYIN.id to ModeAccentPair(light = Color(0xFFE61F47), dark = Color(0xFFFE2C55)),
    Mode.TIKTOK.id to ModeAccentPair(
        light = Color(0xFF008A82),
        dark = Color(0xFF25F4EE),
        onLightFill = Color.White,
        onDarkFill = Color(0xFF071414),
    ),
    Mode.HONGGUO.id to ModeAccentPair(light = Color(0xFFE23D2D), dark = Color(0xFFFF4D3D)),
    Mode.BILI.id to ModeAccentPair(
        light = Color(0xFFD64371),
        dark = Color(0xFFFB7299),
        onLightFill = Color.White,
        onDarkFill = Color(0xFF1A0810),
    ),
    Mode.YOUTUBE.id to ModeAccentPair(light = Color(0xFFD9002B), dark = Color(0xFFFF284D)),
    Mode.RENREN.id to ModeAccentPair(light = Color(0xFF006CE0), dark = Color(0xFF0A84FF)),
    Mode.TVBOX.id to ModeAccentPair(light = Color(0xFF6242E6), dark = Color(0xFF8B6FFF)),
    Mode.DONGPIAN.id to ModeAccentPair(light = Color(0xFF4F46E5), dark = Color(0xFF7A7DFF)),
    Mode.LIVE.id to ModeAccentPair(light = Color(0xFF059669), dark = Color(0xFF10B981)),
    Mode.FANQIE.id to ModeAccentPair(light = Color(0xFFDC4410), dark = Color(0xFFFA541C)),
    Mode.XIMALAYA.id to ModeAccentPair(light = Color(0xFFD94E2C), dark = Color(0xFFF86442)),
)

fun modeAccentFor(mode: Mode, info: ModeInfo?, darkTheme: Boolean): Color {
    val builtIn = BuiltInModeAccents[mode.id]
    if (builtIn != null) return builtIn.accent(darkTheme)
    return info?.accentColor?.let(::parseHex) ?: Color(mode.fallbackAccent)
}

fun onModeAccentInkFor(mode: Mode, darkTheme: Boolean): Color =
    BuiltInModeAccents[mode.id]?.onFill(darkTheme) ?: Color.White

/** Subtle dark cinema canvas mood tint derived from mode for Media Detail. */
fun detailMoodCanvasFor(mode: Mode): Color = when (mode) {
    Mode.HONGGUO, Mode.DOUYIN, Mode.YOUTUBE -> Color(0xFF120A0E)
    Mode.RENREN, Mode.TVBOX -> Color(0xFF0B111C)
    Mode.DONGPIAN -> Color(0xFF0E0E1C)
    Mode.BILI -> Color(0xFF140B11)
    Mode.LIVE, Mode.TIKTOK -> Color(0xFF0A1411)
    Mode.FANQIE, Mode.XIMALAYA -> Color(0xFF120D0B)
    else -> Color(0xFF101218)
}

val LocalMyDouyinColors = staticCompositionLocalOf { BlackHoleDarkTokens }
val LocalOnAccent = staticCompositionLocalOf { Color.White }

object MyDouyinColors {
    val current: MyDouyinColorTokens @Composable @ReadOnlyComposable get() = LocalMyDouyinColors.current
    val onAccent: Color @Composable @ReadOnlyComposable get() = LocalOnAccent.current
}
