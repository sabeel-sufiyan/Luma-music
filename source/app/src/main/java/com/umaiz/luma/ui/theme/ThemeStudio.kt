package com.umaiz.luma.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.umaiz.luma.LumaApplication
import com.umaiz.luma.R
import com.umaiz.luma.data.SavedTheme

/**
 * The sixteen colours a Luma theme is built from.
 *
 * One theme is not a primary and a background: it is the whole palette the app
 * draws from, including the parts that do not usually get a name — the colour
 * of a slider's fill, of the progress bar, of the controls the player uses, and
 * the two ends of the selected/unselected distinction.
 */
data class ThemeColors(
    val primary: Color,
    val secondary: Color,
    val accent: Color,
    val background: Color,
    val surface: Color,
    val card: Color,
    val text: Color,
    val textSecondary: Color,
    val navigationBar: Color,
    val icon: Color,
    val slider: Color,
    val progress: Color,
    val playerControls: Color,
    val selected: Color,
    val unselected: Color,
) {
    fun toArgbList(): List<Long> = listOf(
        primary.toArgb().toLong(),
        secondary.toArgb().toLong(),
        accent.toArgb().toLong(),
        background.toArgb().toLong(),
        surface.toArgb().toLong(),
        card.toArgb().toLong(),
        text.toArgb().toLong(),
        textSecondary.toArgb().toLong(),
        navigationBar.toArgb().toLong(),
        icon.toArgb().toLong(),
        slider.toArgb().toLong(),
        progress.toArgb().toLong(),
        playerControls.toArgb().toLong(),
        selected.toArgb().toLong(),
        unselected.toArgb().toLong(),
    )

    fun toColorList(): List<Color> = listOf(
        primary, secondary, accent, background, surface, card, text, textSecondary,
        navigationBar, icon, slider, progress, playerControls, selected, unselected,
    )

    companion object {
        /** The colours a theme is stored as: sixteen ARGB values, primary first. */
        fun fromArgbList(values: List<Long>): ThemeColors {
            val argbs = values.map { it.toInt() }.toTypedArray()
            fun at(index: Int): Color = Color(
                ((argbs[index] shr 16) and 0xFF).toFloat() / 255f,
                ((argbs[index] shr 8) and 0xFF).toFloat() / 255f,
                (argbs[index] and 0xFF).toFloat() / 255f,
                ((argbs[index] shr 24) and 0xFF).toFloat() / 255f,
            )
            return ThemeColors(
                primary = at(0),
                secondary = at(1),
                accent = at(2),
                background = at(3),
                surface = at(4),
                card = at(5),
                text = at(6),
                textSecondary = at(7),
                navigationBar = at(8),
                icon = at(9),
                slider = at(10),
                progress = at(11),
                playerControls = at(12),
                selected = at(13),
                unselected = at(14),
            )
        }

        /** One colour from a `#rrggbb` string, or the colour it was given. */
        fun fromHex(hex: String, fallback: Color): Color {
            val clean = hex.trim().removePrefix("#").padEnd(6, '0').take(6)
            val value = clean.toLongOrNull(16)
            if (value == null || value < 0L || value > 0xFFFFFFFFL) return fallback
            val argb = value or 0xFF000000L
            return Color(
                ((argb shr 16) and 0xFF).toFloat() / 255f,
                ((argb shr 8) and 0xFF).toFloat() / 255f,
                (argb and 0xFF).toFloat() / 255f,
                ((argb shr 24) and 0xFF).toFloat() / 255f,
            )
        }
    }
}

/** A built-in theme preset: the id its tile uses, its name, and its colours. */
data class ThemePreset(
    val id: String,
    val nameRes: Int,
    val colors: ThemeColors,
)

/** The default Luma palette, before any preset or custom theme is applied. */
val LumaDefaultColors: ThemeColors = ThemeColors(
    primary = Color(0.486f, 0.361f, 0.910f, 1f),
    secondary = Color(0.204f, 0.227f, 0.263f, 1f),
    accent = Color(0.659f, 0.659f, 0.596f, 1f),
    background = Color(0.957f, 0.961f, 0.973f, 1f),
    surface = Color(1f, 1f, 1f, 1f),
    card = Color(1f, 1f, 1f, 1f),
    text = Color(0.078f, 0.086f, 0.102f, 1f),
    textSecondary = Color(0.353f, 0.373f, 0.427f, 1f),
    navigationBar = Color(1f, 1f, 1f, 1f),
    icon = Color(0.078f, 0.086f, 0.102f, 1f),
    slider = Color(0.486f, 0.361f, 0.910f, 1f),
    progress = Color(0.486f, 0.361f, 0.910f, 1f),
    playerControls = Color(0.486f, 0.361f, 0.910f, 1f),
    selected = Color(0.486f, 0.361f, 0.910f, 1f),
    unselected = Color(0.596f, 0.627f, 0.682f, 1f),
)

private fun hex(argb: Long): Color = Color(
    ((argb shr 16) and 0xFF).toFloat() / 255f,
    ((argb shr 8) and 0xFF).toFloat() / 255f,
    (argb and 0xFF).toFloat() / 255f,
    ((argb shr 24) and 0xFF).toFloat() / 255f,
)

/** The built-in presets, each a full palette rather than a colour or two. */
val LumaThemes: List<ThemePreset> = listOf(
    ThemePreset("luma_light", R.string.theme_preset_luma_light, LumaDefaultColors),
    ThemePreset("luma_dark", R.string.theme_preset_luma_dark, LumaDefaultColors.copy(
        background = hex(0xFF0E0F12),
        surface = hex(0xFF15161A),
        card = hex(0xFF1A1C22),
        text = hex(0xFFF7F8FA),
        textSecondary = hex(0xFF9FA4B2),
        navigationBar = hex(0xFF101116),
        secondary = hex(0xFF8A90A0),
        unselected = hex(0xFF454A58),
    )),
    ThemePreset("amoled_black", R.string.theme_preset_amoled_black, LumaDefaultColors.copy(
        background = hex(0xFF000000),
        surface = hex(0xFF050507),
        card = hex(0xFF0A0B0E),
        text = hex(0xFFF7F8FA),
        textSecondary = hex(0xFF9FA4B2),
        navigationBar = hex(0xFF000000),
        secondary = hex(0xFF8A90A0),
        unselected = hex(0xFF454A58),
        primary = hex(0xFF8F7CF0),
    )),
    ThemePreset("lavender_mist", R.string.theme_preset_lavender_mist, LumaDefaultColors.copy(
        primary = hex(0xFF9A7CF0),
        accent = hex(0xFF7C5CE6),
        background = hex(0xFFF6F3FA),
        surface = hex(0xFFFFFFFF),
        card = hex(0xFFF1EDF7),
        text = hex(0xFF221F2E),
        textSecondary = hex(0xFF6E6780),
        navigationBar = hex(0xFFFFFFFF),
        unselected = hex(0xFFB9AED4),
    )),
    ThemePreset("ocean_blue", R.string.theme_preset_ocean_blue, LumaDefaultColors.copy(
        primary = hex(0xFF2E86FF),
        accent = hex(0xFF12A5C0),
        background = hex(0xFFF2F6FA),
        surface = hex(0xFFFFFFFF),
        card = hex(0xFFEFF5FC),
        text = hex(0xFF0E1A2B),
        textSecondary = hex(0xFF54657A),
        navigationBar = hex(0xFFFFFFFF),
        unselected = hex(0xFFB9C6D8),
    )),
    ThemePreset("midnight_blue", R.string.theme_preset_midnight_blue, LumaDefaultColors.copy(
        primary = hex(0xFF3D5AFE),
        accent = hex(0xFF38BDF8),
        background = hex(0xFF0A1020),
        surface = hex(0xFF101830),
        card = hex(0xFF162044),
        text = hex(0xFFE8EEF8),
        textSecondary = hex(0xFF9FA4B2),
        navigationBar = hex(0xFF0A1020),
        secondary = hex(0xFF7C86A0),
        unselected = hex(0xFF454A68),
    )),
    ThemePreset("forest_green", R.string.theme_preset_forest_green, LumaDefaultColors.copy(
        primary = hex(0xFF1F9D63),
        accent = hex(0xFFC9A227),
        background = hex(0xFFF2F7F0),
        surface = hex(0xFFFFFFFF),
        card = hex(0xFFEFF7F0),
        text = hex(0xFF12241A),
        textSecondary = hex(0xFF58705F),
        navigationBar = hex(0xFFFFFFFF),
        unselected = hex(0xFFBCD6C6),
    )),
    ThemePreset("sunset", R.string.theme_preset_sunset, LumaDefaultColors.copy(
        primary = hex(0xFFFF6B4A),
        accent = hex(0xFFF7B733),
        background = hex(0xFFFDF3EC),
        surface = hex(0xFFFFFFFF),
        card = hex(0xFFFBEDE2),
        text = hex(0xFF2B1A12),
        textSecondary = hex(0xFF7A5F50),
        navigationBar = hex(0xFFFFFFFF),
        unselected = hex(0xFFECCDB8),
    )),
    ThemePreset("rose", R.string.theme_preset_rose, LumaDefaultColors.copy(
        primary = hex(0xFFE35D8C),
        accent = hex(0xFFC77DFF),
        background = hex(0xFFFDF2F6),
        surface = hex(0xFFFFFFFF),
        card = hex(0xFFFBEAEF),
        text = hex(0xFF2B141C),
        textSecondary = hex(0xFF7E5663),
        navigationBar = hex(0xFFFFFFFF),
        unselected = hex(0xFFF5C6D2),
    )),
    ThemePreset("graphite", R.string.theme_preset_graphite, LumaDefaultColors.copy(
        background = hex(0xFF17181C),
        surface = hex(0xFF1E2026),
        card = hex(0xFF23252D),
        text = hex(0xFFF2F3F5),
        textSecondary = hex(0xFF9FA4B2),
        navigationBar = hex(0xFF121318),
        secondary = hex(0xFF8A90A0),
        unselected = hex(0xFF454A58),
        primary = hex(0xFFA8A8B0),
    )),
    ThemePreset("minimal_white", R.string.theme_preset_minimal_white, LumaDefaultColors.copy(
        background = hex(0xFFFAFAFA),
        surface = hex(0xFFFFFFFF),
        card = hex(0xFFF4F4F5),
        text = hex(0xFF101014),
        textSecondary = hex(0xFF6E6E76),
        navigationBar = hex(0xFFFFFFFF),
        unselected = hex(0xFFD4D4DA),
    )),
    ThemePreset("material_glass", R.string.theme_preset_material_glass, LumaDefaultColors.copy(
        primary = hex(0xFF7C5CE6),
        accent = hex(0xFF00B8A9),
        background = hex(0xFF1B1C21),
        surface = hex(0xFF22232B),
        card = hex(0xFF282932),
        text = hex(0xFFF7F8FA),
        textSecondary = hex(0xFF9FA4B2),
        navigationBar = hex(0xFF282932),
        secondary = hex(0xFF8A8FA0),
        unselected = hex(0xFF454A58),
    )),
)

/** The names of the sixteen theme colours, in stored order. */
private val COLOR_LABELS = listOf(
    "Primary",
    "Secondary",
    "Accent",
    "Background",
    "Surface",
    "Card",
    "Text",
    "Secondary text",
    "Navigation bar",
    "Icon",
    "Slider",
    "Progress",
    "Player controls",
    "Selected",
    "Unselected",
)

/**
 * The whole Material colour scheme a theme drives, light or dark.
 */
fun ThemeColors.toColorScheme(dark: Boolean): ColorScheme = if (dark) darkColorScheme(
    primary = primary,
    onPrimary = background,
    primaryContainer = surface,
    onPrimaryContainer = text,
    secondary = secondary,
    background = background,
    onBackground = text,
    surface = surface,
    onSurface = text,
    surfaceVariant = card,
    onSurfaceVariant = textSecondary,
    outlineVariant = unselected.copy(alpha = 0.4f),
) else lightColorScheme(
    primary = primary,
    onPrimary = background,
    primaryContainer = surface,
    onPrimaryContainer = text,
    secondary = secondary,
    background = background,
    onBackground = text,
    surface = surface,
    onSurface = text,
    surfaceVariant = card,
    onSurfaceVariant = textSecondary,
    outlineVariant = unselected.copy(alpha = 0.4f),
)

/**
 * The Theme Studio: the built-in presets, the saved custom themes, and the
 * colour editor for the theme being looked at.
 */
@Composable
fun ThemeStudioPage(
    contentPadding: PaddingValues,
    onBack: () -> Unit,
) {
    val context = LocalContext.current
    val app = remember(context) { context.applicationContext as LumaApplication }
    val preferences = app.preferences
    val customThemes by preferences.customThemes.collectAsStateWithLifecycle()
    val activeId by preferences.activeCustomThemeId.collectAsStateWithLifecycle()

    var draft by remember { mutableStateOf<List<Color>?>(null) }
    val effective: List<Color> = draft
        ?: customThemes.firstOrNull { it.id == activeId }?.let { ThemeColors.fromArgbList(it.colors) }?.toColorList()
        ?: LumaDefaultColors.toColorList()

    fun applyTheme(colors: List<Color>) {
        val active = customThemes.firstOrNull { it.id == activeId }
        val saved = preferences.saveCustomTheme(
            name = active?.name ?: "Custom theme",
            colors = colors.map { it.toArgb().toLong() },
            id = active?.id ?: "preset",
        )
        preferences.setActiveCustomTheme(saved.id)
    }

    Column(
        Modifier
            .fillMaxSize()
            .background(effective[3])
            .padding(contentPadding),
    ) {
        Text(
            stringResource(R.string.theme_title),
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp),
        )
        Text(
            stringResource(R.string.page_theme_summary),
            style = MaterialTheme.typography.bodySmall,
            color = InkDim,
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 4.dp),
        )

        Text(
            stringResource(R.string.theme_presets_title),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(start = 20.dp, top = 12.dp, bottom = 4.dp),
        )
        LumaThemes.forEach { preset ->
            ThemeStudioRow(
                name = stringResource(preset.nameRes),
                color = preset.colors.primary,
                selected = false,
                onClick = { applyTheme(preset.colors.toColorList()) },
            )
        }

        Text(
            stringResource(R.string.theme_custom_themes_title),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(start = 20.dp, top = 12.dp, bottom = 4.dp),
        )
        if (customThemes.isEmpty()) {
            Text(
                stringResource(R.string.theme_custom_themes_empty),
                style = MaterialTheme.typography.bodySmall,
                color = InkDim,
                modifier = Modifier.padding(start = 20.dp, end = 20.dp, bottom = 8.dp),
            )
        }
        customThemes.forEach { theme ->
            ThemeStudioRow(
                name = theme.name,
                color = ThemeColors.fromArgbList(theme.colors).primary,
                selected = theme.id == activeId,
                onClick = { applyTheme(ThemeColors.fromArgbList(theme.colors).toColorList()) },
            )
        }

        Text(
            stringResource(R.string.theme_colours_title),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(start = 20.dp, top = 12.dp, bottom = 4.dp),
        )
        val current = draft ?: effective
        COLOR_LABELS.forEachIndexed { index, label ->
            ThemeStudioColorRow(
                label = label,
                color = current[index],
                onChange = { updated ->
                    val base = draft ?: effective
                    draft = base.mapIndexed { i, c -> if (i == index) updated else c }
                },
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { applyTheme(current) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .height(52.dp),
        ) {
            Text(stringResource(R.string.theme_apply))
        }
    }
}

@Composable
private fun ThemeStudioRow(
    name: String,
    color: Color,
    selected: Boolean,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 20.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(modifier = Modifier.size(20.dp).background(color))
        Spacer(modifier = Modifier.size(12.dp))
        Text(
            name,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.weight(1f),
        )
        if (selected) {
            Text("●", style = MaterialTheme.typography.bodyLarge, color = color)
        }
    }
}

@Composable
private fun ThemeStudioColorRow(
    label: String,
    color: Color,
    onChange: (Color) -> Unit,
) {
    Column(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 6.dp),
    ) {
        Text(
            label,
            style = MaterialTheme.typography.bodyMedium,
            color = Ink,
        )
        OutlinedTextField(
            value = "#%06X".format(color.toArgb().and(0xFFFFFF)),
            onValueChange = { raw ->
                onChange(ThemeColors.fromHex(raw, color))
            },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}
