package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape

private val LedgerLightColorScheme = lightColorScheme(
    primary = EmeraldPrimary,
    onPrimary = Color.White,
    primaryContainer = MintContainer,
    onPrimaryContainer = OnMintContainer,
    secondary = EmeraldPrimaryDark,
    onSecondary = Color.White,
    secondaryContainer = CardSubtleSurface,
    onSecondaryContainer = InkPrimary,
    tertiary = WhatsAppGreen,
    onTertiary = Color.White,
    background = PageBackground,
    onBackground = InkPrimary,
    surface = CardWhite,
    onSurface = InkPrimary,
    surfaceVariant = CardSubtleSurface,
    onSurfaceVariant = InkSecondary,
    outline = CardOutline,
    outlineVariant = CardOutline,
    error = CreditRed,
    onError = Color.White,
    errorContainer = CreditRedContainer,
    onErrorContainer = OnCreditRedContainer
)

private val LedgerShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun CreditLedgerTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LedgerLightColorScheme,
        typography = Typography,
        shapes = LedgerShapes,
        content = content
    )
}
