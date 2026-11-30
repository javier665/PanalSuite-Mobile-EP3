package cl.panalbit.panalsuite.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cl.panalbit.panalsuite.model.Status
import cl.panalbit.panalsuite.ui.theme.PanalStatusColors

@Composable
fun StatusChip(status: Status, modifier: Modifier = Modifier) {
    val palette = when (status) {
        Status.NEW -> PanalStatusColors.new
        Status.IN_PROGRESS -> PanalStatusColors.inProgress
        Status.RESOLVED -> PanalStatusColors.resolved
    }
    Text(
        text = status.label,
        color = palette.onContainer,
        style = MaterialTheme.typography.labelMedium,
        modifier = modifier
            .background(palette.container, RoundedCornerShape(100))
            .padding(horizontal = 12.dp, vertical = 5.dp)
    )
}

/** Solo se muestra cuando la prioridad declarada es alta: la ausencia también comunica. */
@Composable
fun PriorityTag(priority: String, modifier: Modifier = Modifier) {
    if (!priority.equals("Alta", ignoreCase = true)) return
    val palette = PanalStatusColors.highPriority
    Text(
        text = "Prioridad alta",
        color = palette.onContainer,
        style = MaterialTheme.typography.labelSmall,
        modifier = modifier
            .background(palette.container, RoundedCornerShape(100))
            .padding(horizontal = 10.dp, vertical = 4.dp)
    )
}
