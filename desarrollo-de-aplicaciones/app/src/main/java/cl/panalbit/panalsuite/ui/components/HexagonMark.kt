package cl.panalbit.panalsuite.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.cos
import kotlin.math.sin

/**
 * Celda hexagonal: la referencia directa a "Panal" (colmena). Es el único motivo
 * geométrico de la identidad y se reserva para el isotipo y, como mucho, un acento
 * por pantalla, para que siga leyéndose como una decisión y no como decoración repetida.
 */
val HexagonShape = GenericShape { size, _ ->
    val r = size.minDimension / 2f
    val cx = size.width / 2f
    val cy = size.height / 2f
    for (i in 0 until 6) {
        val angle = Math.toRadians((60 * i - 90).toDouble())
        val x = (cx + r * cos(angle)).toFloat()
        val y = (cy + r * sin(angle)).toFloat()
        if (i == 0) moveTo(x, y) else lineTo(x, y)
    }
    close()
}

@Composable
fun HexagonMark(
    modifier: Modifier = Modifier,
    size: Dp = 36.dp,
    background: Color = MaterialTheme.colorScheme.primary,
    content: String = "P"
) {
    Box(
        modifier = modifier.size(size).background(background, HexagonShape),
        contentAlignment = Alignment.Center
    ) {
        if (content.isNotEmpty()) {
            Text(content, color = MaterialTheme.colorScheme.onPrimary, fontWeight = FontWeight.Black, style = MaterialTheme.typography.titleMedium)
        }
    }
}
