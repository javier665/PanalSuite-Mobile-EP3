package cl.panalbit.panalsuite.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.DoneAll
import androidx.compose.material.icons.filled.PendingActions
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cl.panalbit.panalsuite.data.PanalViewModel
import cl.panalbit.panalsuite.model.Status

@Composable
fun SummaryScreen(vm: PanalViewModel) {
    val total = vm.tickets.size
    val progress = vm.tickets.count { it.status == Status.IN_PROGRESS }
    val resolved = vm.tickets.count { it.status == Status.RESOLVED }
    val high = vm.tickets.count { it.priority == "Alta" && it.status != Status.RESOLVED }

    Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Panel de control", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Text("Indicadores operativos y estado de las integraciones.", color = MaterialTheme.colorScheme.onSurfaceVariant)

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
            Metric("Total", total.toString(), Modifier.weight(1f))
            Metric("En curso", progress.toString(), Modifier.weight(1f))
            Metric("Resueltas", resolved.toString(), Modifier.weight(1f))
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Alertas", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.WarningAmber, null, tint = MaterialTheme.colorScheme.error)
                    Spacer(Modifier.width(8.dp))
                    Text(if (high > 0) "$high solicitud(es) de prioridad alta pendientes" else "No hay prioridades altas pendientes")
                }
            }
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Integraciones", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                IntegrationRow("Microservicio solicitudes", vm.online)
                IntegrationRow("Microservicio usuarios", vm.users.isNotEmpty())
                IntegrationRow("API externa clima", vm.weather != null)
                vm.weather?.let { Text("Santiago: ${it.temperature} °C · viento ${it.windSpeed} km/h", style = MaterialTheme.typography.bodySmall) }
            }
        }
    }
}

@Composable private fun Metric(label: String, value: String, modifier: Modifier) {
    Card(modifier) { Column(Modifier.padding(14.dp)) {
        Text(value, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Black)
        Text(label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }}
}
@Composable private fun IntegrationRow(label: String, ok: Boolean) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        Text(label); Text(if (ok) "Conectado" else "Local", color = if (ok) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
