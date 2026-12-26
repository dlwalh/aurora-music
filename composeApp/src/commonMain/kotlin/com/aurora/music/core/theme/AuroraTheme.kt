package com.aurora.music.core.theme

import androidx.compose.ui.graphics.Color

data class AuroraThemeConfig(
    val accent: Color = Color(0xFF9B8CFF),
    val background: Color = Color(0xFF0B0D12),
    val surface: Color = Color(0xCC1A1D27),
    val blurEnabled: Boolean = true,
    val blurIntensity: Float = 22f,
    val cornerRadius: Float = 24f,
)

object AuroraPalette {
    val TextPrimary = Color(0xFFF4F2FA)
    val TextSecondary = Color(0xFFA7A5B2)
    val Border = Color(0x26FFFFFF)
    val DeepBackground = Color(0xFF0B0D12)
    val GlassSurface = Color(0xB31B1E29)
}
