package cl.panalbit.panalsuite.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cl.panalbit.panalsuite.domain.TicketValidator

@Composable
fun CreateTicketScreen(onCreate: (String, String, String, String) -> Unit) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Soporte interno") }
    var priority by remember { mutableStateOf("Media") }
    var touched by remember { mutableStateOf(false) }
    val valid = TicketValidator.isValid(title, description)

    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Nueva solicitud", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Text("Registra el requerimiento con información suficiente para que el equipo pueda resolverlo.",
            color = MaterialTheme.colorScheme.onSurfaceVariant)

        OutlinedTextField(title, { title = it }, label = { Text("Título *") },
            supportingText = { if (touched && !TicketValidator.isTitleValid(title)) Text("Escribe al menos 5 caracteres") },
            isError = touched && !TicketValidator.isTitleValid(title), modifier = Modifier.fillMaxWidth())
        OutlinedTextField(description, { description = it }, label = { Text("Descripción *") },
            minLines = 4, supportingText = { if (touched && !TicketValidator.isDescriptionValid(description)) Text("Describe el problema con al menos 10 caracteres") },
            isError = touched && !TicketValidator.isDescriptionValid(description), modifier = Modifier.fillMaxWidth())

        Text("Categoría", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
            listOf("Infraestructura", "Operaciones", "Soporte interno").forEach { option ->
                FilterChip(selected = category == option, onClick = { category = option }, label = { Text(option) })
            }
        }
        Text("Prioridad", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("Baja", "Media", "Alta").forEach { option ->
                FilterChip(selected = priority == option, onClick = { priority = option }, label = { Text(option) })
            }
        }
        Button(
            onClick = { touched = true; if (valid) { onCreate(title.trim(), description.trim(), category, priority); title=""; description=""; touched=false } },
            enabled = valid, modifier = Modifier.fillMaxWidth().height(52.dp)
        ) {
            Icon(Icons.Default.Send, null); Spacer(Modifier.width(8.dp)); Text("Enviar solicitud")
        }
        Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)) {
            Column(Modifier.padding(16.dp)) {
                Text("Flujo de datos", fontWeight = FontWeight.Bold)
                Text("Formulario → Retrofit → microservicio Spring Boot → base de datos → respuesta a la app.",
                    style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}
