package cl.panalbit.panalsuite.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cl.panalbit.panalsuite.data.PanalViewModel
import cl.panalbit.panalsuite.model.Status
import cl.panalbit.panalsuite.model.Ticket
import cl.panalbit.panalsuite.model.Role

@Composable
fun TicketDetailDialog(ticket: Ticket, vm: PanalViewModel, onDismiss: () -> Unit) {
    var note by remember(ticket.id) { mutableStateOf("") }
    var status by remember(ticket.id, ticket.status) { mutableStateOf(ticket.status) }

    AlertDialog(onDismissRequest = onDismiss,
        title = { Column { Text(ticket.code, style = MaterialTheme.typography.labelLarge); Text(ticket.title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold) } },
        text = {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                item { Text(ticket.description, style = MaterialTheme.typography.bodyMedium) }
                item { Text("${ticket.category} · ${ticket.branch}", color = MaterialTheme.colorScheme.onSurfaceVariant) }
                item { Text("Responsable: ${ticket.assignee ?: "Sin asignar"}", style = MaterialTheme.typography.bodySmall) }
                item {
                    Text("Estado", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Status.entries.forEach { s ->
                            FilterChip(
                                selected = status == s,
                                onClick = { status = s },
                                enabled = vm.role != Role.REQUESTER,
                                label = { Text(s.label) }
                            )
                        }
                    }
                }
                item {
                    OutlinedTextField(
                        value = note,
                        onValueChange = { note = it },
                        label = { Text("Comentario de trazabilidad") },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 2,
                        enabled = vm.role != Role.REQUESTER
                    )
                }
                item {
                    Text("Historial", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    ticket.trace.reversed().forEach { Text("• $it", style = MaterialTheme.typography.bodySmall) }
                }
            }
        },
        confirmButton = {
            if (vm.role != Role.REQUESTER) {
                TextButton(onClick = {
                    vm.update(ticket, status, note)
                    onDismiss()
                }) {
                    Text("Guardar")
                }
            }
        },
        dismissButton = {
            Row {
                if (vm.role == Role.SUPERVISOR) {
                    TextButton(onClick = {
                        vm.delete(ticket)
                        onDismiss()
                    }) {
                        Icon(Icons.Default.Delete, contentDescription = null)
                        Spacer(Modifier.width(4.dp))
                        Text("Eliminar")
                    }
                }
                TextButton(onClick = onDismiss) {
                    Text("Cerrar")
                }
            }
        }
    )
}
