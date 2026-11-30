package cl.panalbit.panalsuite.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Honey600,
    onPrimary = Color.White,
    primaryContainer = Honey100,
    onPrimaryContainer = Hive900,
    secondary = Hive700,
    onSecondary = Color.White,
    secondaryContainer = Linen100,
    onSecondaryContainer = Hive900,
    tertiary = Sage600,
    onTertiary = Color.White,
    background = Linen050,
    onBackground = Hive900,
    surface = Color.White,
    onSurface = Hive900,
    surfaceVariant = Linen100,
    onSurfaceVariant = Hive700,
    outline = Hive400,
    error = Clay600,
    onError = Color.White,
    errorContainer = Clay100,
    onErrorContainer = Clay600
)

private val DarkColors = darkColorScheme(
    primary = Honey500,
    onPrimary = Hive900,
    primaryContainer = Hive700,
    onPrimaryContainer = Honey100,
    secondary = Honey100,
    onSecondary = Hive900,
    secondaryContainer = Hive700,
    onSecondaryContainer = Honey100,
    tertiary = Sage100,
    onTertiary = Sage600,
    background = DarkSurface,
    onBackground = Honey050,
    surface = DarkSurfaceVariant,
    onSurface = Honey050,
    surfaceVariant = Hive700,
    onSurfaceVariant = Honey100,
    outline = Hive400,
    error = Clay100,
    onError = Clay600,
    errorContainer = Clay600,
    onErrorContainer = Clay100
)

/** Par tono/contenido para una etiqueta de estado, consistente en claro y oscuro. */
data class StatusPalette(val container: Color, val onContainer: Color)

object PanalStatusColors {
    val new: StatusPalette
        @Composable get() = if (isSystemInDarkTheme()) StatusPalette(Hive700, Slate100) else StatusPalette(Slate100, Slate600)

    val inProgress: StatusPalette
        @Composable get() = if (isSystemInDarkTheme()) StatusPalette(Hive700, Honey100) else StatusPalette(Honey100, Honey600)

    val resolved: StatusPalette
        @Composable get() = if (isSystemInDarkTheme()) StatusPalette(Hive700, Sage100) else StatusPalette(Sage100, Sage600)

    val highPriority: StatusPalette
        @Composable get() = if (isSystemInDarkTheme()) StatusPalette(Hive700, Clay100) else StatusPalette(Clay100, Clay600)
}

@Composable
fun PanalSuiteTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = PanalTypography,
        shapes = PanalShapes,
        content = content
    )
}
