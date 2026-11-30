package cl.panalbit.panalsuite

import cl.panalbit.panalsuite.data.TicketDto
import cl.panalbit.panalsuite.data.UserDto
import cl.panalbit.panalsuite.data.toDomain
import cl.panalbit.panalsuite.model.Status
import org.junit.Assert.*
import org.junit.Test

class ApiMappingTest {

    private fun ticket(
        id: Long? = 1L,
        status: String = "NEW",
        assignee: String? = null
    ) = TicketDto(
        id = id,
        title = "Problema POS",
        description = "Terminal sin conexion",
        category = "Infraestructura",
        priority = "Alta",
        status = status,
        branch = "Sucursal Centro",
        assignee = assignee
    )

    @Test
    fun convierteTicketCorrectamente() {
        val result = ticket().toDomain()

        assertEquals(1L, result.id)
        assertEquals("PS-1001", result.code)
        assertEquals("Problema POS", result.title)
        assertEquals("Terminal sin conexion", result.description)
        assertEquals("Infraestructura", result.category)
        assertEquals("Alta", result.priority)
        assertEquals("Sucursal Centro", result.branch)
        assertEquals(Status.NEW, result.status)
        assertEquals("Sincronizada", result.created)
        assertEquals(
            listOf("Dato recibido desde microservicio"),
            result.trace
        )
    }

    @Test
    fun ticketSinId() {
        val result = ticket(id = null).toDomain()

        assertEquals(0L, result.id)
        assertEquals("NUEVA", result.code)
    }

    @Test
    fun estadoEnProgreso() {
        val result = ticket(status = "IN_PROGRESS").toDomain()

        assertEquals(Status.IN_PROGRESS, result.status)
    }

    @Test
    fun estadoResuelto() {
        val result = ticket(status = "RESOLVED").toDomain()

        assertEquals(Status.RESOLVED, result.status)
    }

    @Test
    fun estadoInvalidoUsaNew() {
        val result = ticket(status = "INVALIDO").toDomain()

        assertEquals(Status.NEW, result.status)
    }

    @Test
    fun ticketConResponsable() {
        val result = ticket(assignee = "Carlos").toDomain()

        assertEquals("Carlos", result.assignee)
    }

    @Test
    fun ticketSinResponsable() {
        val result = ticket().toDomain()

        assertNull(result.assignee)
    }

    @Test
    fun convierteUsuarioCorrectamente() {
        val result = UserDto(
            1L,
            "Carlos",
            "OPERATOR",
            "carlos@example.com"
        ).toDomain()

        assertEquals(1L, result.id)
        assertEquals("Carlos", result.name)
        assertEquals("OPERATOR", result.role)
        assertEquals("carlos@example.com", result.email)
    }

    @Test
    fun usuarioSinId() {
        val result = UserDto(
            null,
            "Carlos",
            "OPERATOR",
            "carlos@example.com"
        ).toDomain()

        assertEquals(0L, result.id)
    }
}