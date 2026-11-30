package cl.panalbit.panalsuite.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.AddCircle
import androidx.compose.material.icons.outlined.Inbox
import androidx.compose.material.icons.outlined.Insights
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import cl.panalbit.panalsuite.data.PanalViewModel
import cl.panalbit.panalsuite.ui.components.HexagonMark
import cl.panalbit.panalsuite.ui.components.RoleSelector
import cl.panalbit.panalsuite.ui.screens.*
import cl.panalbit.panalsuite.ui.theme.PanalSuiteTheme
import kotlinx.coroutines.launch
import androidx.compose.material3.ExperimentalMaterial3Api

private data class Destination(val label: String, val icon: androidx.compose.ui.graphics.vector.ImageVector)
private val destinations = listOf(
    Destination("Bandeja", Icons.Outlined.Inbox),
    Destination("Crear", Icons.Outlined.AddCircle),
    Destination("Resumen", Icons.Outlined.Insights)
)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PanalSuiteApp(vm: PanalViewModel = viewModel()) {
    var tab by remember { mutableIntStateOf(0) }
    val snack = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    LaunchedEffect(vm.lastMessage) {
        vm.lastMessage?.let { msg -> scope.launch { snack.showSnackbar(msg) }; vm.consumeMessage() }
    }

    PanalSuiteTheme {
        Scaffold(
            snackbarHost = { SnackbarHost(snack) },
            topBar = {
                Column {
                    TopAppBar(
                        title = {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                HexagonMark(size = 30.dp)
                                Spacer(Modifier.width(10.dp))
                                Column {
                                    Text("PanalSuite", fontWeight = FontWeight.Bold)
                                    Text("Gestión inteligente de solicitudes", style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        },
                        actions = {
                            IconButton(onClick = { vm.refresh() }) { Icon(Icons.Default.Refresh, "Sincronizar") }
                        }
                    )
                    LinearProgressIndicator(
                        modifier = Modifier.fillMaxWidth(),
                        progress = { if (vm.loading) 0.7f else 1f }
                    )

                }
            },
            bottomBar = {
                NavigationBar {
                    destinations.forEachIndexed { i, d ->
                        NavigationBarItem(selected = tab == i, onClick = { tab = i },
                            icon = { Icon(d.icon, d.label) }, label = { Text(d.label) })
                    }
                }
            }
        ) { padding ->
            Column(Modifier.padding(padding).fillMaxSize()) {
                RoleSelector(vm.role, { vm.role = it }, Modifier.padding(horizontal = 16.dp, vertical = 8.dp))
                when (tab) {
                    0 -> InboxScreen(vm)
                    1 -> CreateTicketScreen { t,d,c,p -> vm.create(t,d,c,p); tab = 0 }
                    else -> SummaryScreen(vm)
                }
            }
        }
    }
    vm.selected?.let { TicketDetailDialog(it, vm) { vm.selected = null } }
}
