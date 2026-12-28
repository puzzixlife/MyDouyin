package dev.margbug.mydouyin.tv.ui.designsystem.miuix

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import dev.margbug.mydouyin.tv.ui.designsystem.MyDouyinColors
import dev.margbug.mydouyin.tv.ui.designsystem.PhoneIcon
import dev.margbug.mydouyin.tv.ui.designsystem.PhoneIconButton
import dev.margbug.mydouyin.tv.ui.designsystem.PhoneIcons
import dev.margbug.mydouyin.tv.ui.designsystem.PhoneText

/**
 * MIUIX (HyperOS) components for the phone build: the icon tile, top app bar and grouped rows of
 * the MIUI layout language. Controls keep living in `PhonePrimitives` and take the MIUIX palette
 * through `MyDouyinColors`; these pieces are the ones whose *layout* is distinctively MIUIX.
 */

/**
 * HyperOS 设置行图标砖：30dp 圆角方砖 + 主色字形。默认为轻着色砖（主色 14% / 22% 底 +
 * 主色字形），保持整页色彩克制；[solid] 可换成实色砖 + 白字形的高饱和形态。
 */
@Composable
fun MiuixIconTile(
    icon: ImageVector,
    modifier: Modifier = Modifier,
    tint: Color = MiuixTheme.colors.primary,
    solid: Boolean = false,
) {
    val dark = MyDouyinColors.current.isDark
    val container = if (solid) tint else tint.copy(alpha = if (dark) 0.22f else 0.14f)
    val glyph = if (solid) MiuixTheme.colors.onPrimary else tint
    Box(
        modifier = modifier
            .size(MiuixDimens.iconTileSize)
            .clip(RoundedCornerShape(MiuixShape.iconTile))
            .background(container),
        contentAlignment = Alignment.Center,
    ) {
        PhoneIcon(icon = icon, modifier = Modifier.size(MiuixDimens.iconTileGlyph), tint = glyph)
    }
}

/**
 * MIUIX 顶栏：56dp，居中标题（17sp SemiBold），左侧返回雪佛龙（无底色圆形按钮），
 * 右侧动作区。与 HyperOS 二级页面的导航栏一致。
 */
@Composable
fun MiuixTopAppBar(
    title: String,
    onBack: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
    backContentDescription: String = "返回",
    actions: @Composable RowScope.() -> Unit = {},
) {
    val tokens = MyDouyinColors.current
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(MiuixDimens.topBarHeight)
            .padding(horizontal = 8.dp),
    ) {
        if (onBack != null) {
            PhoneIconButton(
                icon = PhoneIcons.ArrowLeft,
                contentDescription = backContentDescription,
                onClick = onBack,
                modifier = Modifier.align(Alignment.CenterStart),
                containerColor = Color.Transparent,
                borderColor = Color.Transparent,
                tint = tokens.textPrimary,
            )
        }
        PhoneText(
            text = title,
            style = MiuixType.title,
            color = tokens.textPrimary,
            maxLines = 1,
            modifier = Modifier
                .align(Alignment.Center)
                .padding(horizontal = 56.dp),
        )
        Row(
            modifier = Modifier.align(Alignment.CenterEnd),
            verticalAlignment = Alignment.CenterVertically,
            content = actions,
        )
    }
}

/** MIUIX 分组行文字块（标题 + 可选副标题），供 SuperArrow / SuperSwitch 行共用。 */
@Composable
fun MiuixRowLabel(
    title: String,
    subtitle: String?,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    val tokens = MyDouyinColors.current
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(2.dp)) {
        PhoneText(
            text = title,
            style = MiuixType.rowTitle,
            color = tokens.textPrimary.copy(alpha = if (enabled) 1f else 0.55f),
            maxLines = 1,
        )
        if (subtitle != null) {
            PhoneText(
                text = subtitle,
                style = MiuixType.rowSubtitle,
                color = tokens.textSecondary,
                maxLines = 2,
            )
        }
    }
}

/**
 * MIUIX SuperArrow 行：图标砖 + 标题/副标题 + 值文字 + 雪佛龙。设置页值行的统一形态。
 */
@Composable
fun MiuixSuperArrow(
    title: String,
    value: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    subtitle: String? = null,
    valueColor: Color = MyDouyinColors.current.textSecondary,
    showChevron: Boolean = true,
) {
    val tokens = MyDouyinColors.current
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(MiuixDimens.rowMinHeight)
            .clip(RoundedCornerShape(MiuixShape.button))
            .semantics { contentDescription = title }
            .clickable(role = Role.Button, onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        if (icon != null) MiuixIconTile(icon)
        MiuixRowLabel(title = title, subtitle = subtitle, modifier = Modifier.weight(1f))
        PhoneText(
            text = value,
            style = MiuixType.rowValue,
            color = valueColor,
            maxLines = 1,
            modifier = Modifier.padding(start = 8.dp),
        )
        if (showChevron) {
            PhoneIcon(
                icon = PhoneIcons.ChevronRight,
                modifier = Modifier.size(MiuixDimens.chevron),
                tint = tokens.textTertiary,
            )
        }
    }
}
