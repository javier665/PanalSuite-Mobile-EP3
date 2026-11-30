package cl.panalbit.panalsuite

import android.app.Application
import cl.panalbit.panalsuite.data.PanalRepository
import cl.panalbit.panalsuite.model.Status
import cl.panalbit.panalsuite.model.Ticket
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [28])
class PanalRepositoryTest {

    @Test
    fun guardarYRecuperarSolicitudes() = runBlocking {
        val context = RuntimeEnvironment.getApplication()
        val repo = PanalRepository(context)

        val ticket = Ticket(
            id = 1L,
            code = "PS-1001",
            title = "Problema POS",
            description = "Terminal sin conexion",
            category = "Infraestructura",
            priority = "Alta",
            status = Status.NEW,
            branch = "Sucursal Centro",
            assignee = "Operador",
            created = "Hoy",
            trace = listOf("Solicitud creada")
        )

        repo.saveLocal(listOf(ticket))

        val resultado = repo.loadLocal()

        assertEquals(1, resultado.size)
        assertEquals(ticket, resultado.first())
    }

    @Test
    fun guardarListaVacia() = runBlocking {
        val context = RuntimeEnvironment.getApplication()
        val repo = PanalRepository(context)

        repo.saveLocal(emptyList())

        assertTrue(repo.loadLocal().isEmpty())
    }

    @Test
    fun guardarSolicitudSinAsignar() = runBlocking {
        val context = RuntimeEnvironment.getApplication()
        val repo = PanalRepository(context)

        val ticket = Ticket(
            id = 2L,
            code = "PS-1002",
            title = "Solicitud nueva",
            description = "Solicitud sin operador",
            category = "Soporte",
            priority = "Media",
            status = Status.NEW,
            branch = "Sucursal Centro",
            assignee = null,
            created = "Hoy"
        )

        repo.saveLocal(listOf(ticket))

        val resultado = repo.loadLocal()

        assertEquals(ticket, resultado.first())
        assertNull(resultado.first().assignee)
        assertTrue(resultado.first().trace.isEmpty())
    }
}