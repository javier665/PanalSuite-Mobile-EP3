package cl.panalbit.panalsuite.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Inbox
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cl.panalbit.panalsuite.data.PanalViewModel
import cl.panalbit.panalsuite.ui.components.TicketCard

@Composable
fun InboxScreen(vm: PanalViewModel) {
    if (vm.tickets.isEmpty() && vm.loading) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
        return
    }
    if (vm.tickets.isEmpty()) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(Icons.Default.Inbox, null, modifier = Modifier.size(48.dp))
                Spacer(Modifier.height(12.dp)); Text("Sin solicitudes")
                Text("Crea una nueva solicitud para comenzar.", color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }; return
    }
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Column(Modifier.padding(bottom = 4.dp)) {
                Text("Mi bandeja", style = MaterialTheme.typography.headlineSmall)
                Text("${vm.tickets.size} solicitudes · ${if (vm.online) "sincronizadas" else "modo local"}",
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        items(vm.tickets, key = { it.id }) { ticket -> TicketCard(ticket) { vm.selected = ticket } }
    }
}
