package cl.panalbit.panalsuite.data

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import cl.panalbit.panalsuite.model.*
import kotlinx.coroutines.launch

class PanalViewModel(app: Application) : AndroidViewModel(app) {
    private val repo = PanalRepository(app)
    var role by mutableStateOf(Role.OPERATOR)
    var online by mutableStateOf(false)
    var loading by mutableStateOf(true)
    var error by mutableStateOf<String?>(null)
    var tickets by mutableStateOf<List<Ticket>>(emptyList()); private set
    var users by mutableStateOf<List<User>>(emptyList()); private set
    var weather by mutableStateOf<Weather?>(null); private set
    var selected by mutableStateOf<Ticket?>(null)
    var lastMessage by mutableStateOf<String?>(null); private set

    init { refresh() }

    fun refresh() {
        viewModelScope.launch {
            loading = true; error = null
            val local = repo.loadLocal()
            if (local.isNotEmpty()) tickets = local
            try {
                val pendientes = tickets.filter { it.id < 0 }

                for (ticket in pendientes) {
                    val body = TicketDto(
                        null,
                        ticket.title,
                        ticket.description,
                        ticket.category,
                        ticket.priority,
                        ticket.status.name,
                        ticket.branch,
                        ticket.assignee
                    )

                    val created = ApiFactory.solicitudes.create(body).toDomain()

                    tickets = tickets.map {
                        if (it.id == ticket.id) created else it
                    }

                    repo.saveLocal(tickets)
                }

                val anteriores = tickets.associateBy { it.id }

                tickets = ApiFactory.solicitudes.getAll().map {
                    val remoto = it.toDomain()
                    val anterior = anteriores[remoto.id]

                    remoto.copy(
                        trace = anterior?.trace ?: remoto.trace
                    )
                }
                users = ApiFactory.usuarios.getAll().map { it.toDomain() }
                val w = ApiFactory.weather.current(-33.4489, -70.6693)
                weather = w.current_weather?.let { Weather(it.temperature, it.temperature, it.windspeed) }
                online = true
                repo.saveLocal(tickets)
                lastMessage = "Datos sincronizados correctamente"
            } catch (e: Exception) {
                online = false
                if (tickets.isEmpty()) tickets = sampleTickets()
                error = "Sin conexión con el backend. Se muestran datos locales."
            } finally { loading = false }
        }
    }

    fun create(title: String, description: String, category: String, priority: String) {
        val body = TicketDto(null, title, description, category, priority, "NEW", "Sucursal Centro", null)
        if (role != Role.REQUESTER) {
            lastMessage = "Solo el solicitante puede crear solicitudes"
            return
        }
        viewModelScope.launch {
            try {
                val created = ApiFactory.solicitudes.create(body).toDomain()
                tickets = listOf(created) + tickets
                online = true
                lastMessage = "${created.code} creada en el microservicio"
            } catch (_: Exception) {
                val local = Ticket(
                    id = -System.currentTimeMillis(), code = "LOCAL-${tickets.size + 1}",
                    title = title, description = description, category = category, priority = priority,
                    status = Status.NEW, branch = "Sucursal Centro", assignee = null, created = "Hoy",
                    trace = listOf("Solicitud creada localmente")
                )
                tickets = listOf(local) + tickets
                online = false
                lastMessage = "Solicitud guardada localmente"
            }
            repo.saveLocal(tickets)
        }
    }

    fun update(ticket: Ticket, status: Status, note: String) {
        if (role == Role.REQUESTER) {
            lastMessage = "El solicitante no puede modificar solicitudes"
            return
        }
        viewModelScope.launch {
            val body = TicketDto(ticket.id.takeIf { it > 0 }, ticket.title, ticket.description, ticket.category,
                ticket.priority, status.name, ticket.branch, ticket.assignee)
            try {
                val updated = ApiFactory.solicitudes.update(ticket.id, body).toDomain()
                tickets = tickets.map { if (it.id == ticket.id) updated.copy(trace = ticket.trace + "${status.label}: ${note.ifBlank { "Actualización de estado" }}") else it }
                online = true
                lastMessage = "${ticket.code} actualizado en el backend"
            } catch (_: Exception) {
                tickets = tickets.map { if (it.id == ticket.id) it.copy(status = status, trace = it.trace + "${status.label}: ${note.ifBlank { "Actualización local" }}") else it }
                online = false
                lastMessage = "${ticket.code} actualizado localmente"
            }
            selected = tickets.firstOrNull { it.id == ticket.id }
            repo.saveLocal(tickets)
        }
    }

    fun delete(ticket: Ticket) {
        if (role != Role.SUPERVISOR) {
            lastMessage = "Solo el supervisor puede eliminar solicitudes"
            return
        }
        viewModelScope.launch {
            try { if (ticket.id > 0) ApiFactory.solicitudes.delete(ticket.id) } catch (_: Exception) {}
            tickets = tickets.filterNot { it.id == ticket.id }
            selected = null
            repo.saveLocal(tickets)
            lastMessage = "${ticket.code} eliminada"
        }
    }

    fun consumeMessage() { lastMessage = null }

    private fun sampleTickets() = listOf(
        Ticket(1,"PS-1001","Terminal POS sin conexión","El equipo de caja perdió conectividad durante la jornada.","Infraestructura","Alta",Status.IN_PROGRESS,"Farmacia Providencia","María Soto","04 nov, 09:10",listOf("Asignada a María Soto","Diagnóstico iniciado")),
        Ticket(2,"PS-1002","Reposición de insumos","Se requiere reposición para continuar la operación.","Operaciones","Media",Status.NEW,"Tienda Alameda","Carlos Vega","04 nov, 08:30",listOf("Solicitud creada")),
        Ticket(3,"PS-1003","Acceso a reporte de ventas","Se habilitó el permiso solicitado para el usuario.","Soporte interno","Baja",Status.RESOLVED,"Casa matriz","Ana Pérez","03 nov, 16:40",listOf("Permiso habilitado","Solicitud resuelta"))
    )
}
