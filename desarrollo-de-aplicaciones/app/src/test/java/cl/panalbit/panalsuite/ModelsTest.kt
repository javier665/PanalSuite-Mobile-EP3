
package cl.panalbit.panalsuite

import cl.panalbit.panalsuite.model.*
import org.junit.Assert.*
import org.junit.Test

class ModelsTest {

    @Test
    fun rolesTienenEtiquetasCorrectas() {
        assertEquals("Solicitante", Role.REQUESTER.label)
        assertEquals("Resolutor", Role.OPERATOR.label)
        assertEquals("Supervisor", Role.SUPERVISOR.label)
    }

    @Test
    fun estadosTienenEtiquetasCorrectas() {
        assertEquals("Nueva", Status.NEW.label)
        assertEquals("En curso", Status.IN_PROGRESS.label)
        assertEquals("Resuelta", Status.RESOLVED.label)
    }

    @Test
    fun ticketConDatosCorrectos() {
        val ticket = Ticket(
            1L, "PS-1001", "Problema POS",
            "Terminal sin conexion",
            "Infraestructura", "Alta",
            Status.NEW, "Sucursal Centro",
            null, "Hoy"
        )

        assertEquals(1L, ticket.id)
        assertEquals("PS-1001", ticket.code)
        assertEquals("Problema POS", ticket.title)
        assertEquals("Terminal sin conexion", ticket.description)
        assertEquals("Infraestructura", ticket.category)
        assertEquals("Alta", ticket.priority)
        assertEquals(Status.NEW, ticket.status)
        assertEquals("Sucursal Centro", ticket.branch)
        assertNull(ticket.assignee)
        assertEquals("Hoy", ticket.created)
        assertTrue(ticket.trace.isEmpty())
    }

    @Test
    fun ticketPermiteActualizarEstado() {
        val ticket = Ticket(
            1L, "PS-1001", "Problema POS",
            "Terminal sin conexion",
            "Infraestructura", "Alta",
            Status.NEW, "Sucursal Centro",
            null, "Hoy"
        )

        val actualizado = ticket.copy(
            status = Status.RESOLVED,
            assignee = "Operador",
            trace = listOf("Solicitud resuelta")
        )

        assertEquals(Status.RESOLVED, actualizado.status)
        assertEquals("Operador", actualizado.assignee)
        assertEquals(
            listOf("Solicitud resuelta"),
            actualizado.trace
        )
        assertEquals(Status.NEW, ticket.status)
        assertEquals(ticket.id, actualizado.id)
    }

    @Test
    fun usuarioConDatosCorrectos() {
        val user = User(
            1L, "Carlos", "OPERATOR",
            "carlos@example.com"
        )

        assertEquals(1L, user.id)
        assertEquals("Carlos", user.name)
        assertEquals("OPERATOR", user.role)
        assertEquals("carlos@example.com", user.email)
    }

    @Test
    fun climaConDatosCorrectos() {
        val weather = Weather(20.0, 19.0, 12.0)

        assertEquals(20.0, weather.temperature, 0.001)
        assertEquals(19.0, weather.apparentTemperature, 0.001)
        assertEquals(12.0, weather.windSpeed, 0.001)
    }

    @Test
    fun climaPermiteTemperaturasNegativas() {
        val weather = Weather(-2.0, -5.0, 0.0)

        assertEquals(-2.0, weather.temperature, 0.001)
        assertEquals(-5.0, weather.apparentTemperature, 0.001)
        assertEquals(0.0, weather.windSpeed, 0.001)
    }
}
