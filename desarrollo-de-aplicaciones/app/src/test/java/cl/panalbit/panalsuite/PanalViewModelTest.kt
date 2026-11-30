package cl.panalbit.panalsuite

import android.app.Application
import cl.panalbit.panalsuite.data.*
import cl.panalbit.panalsuite.model.*
import io.mockk.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.*
import org.junit.*
import org.junit.Assert.*

@OptIn(ExperimentalCoroutinesApi::class)
class PanalViewModelTest {

    private val dispatcher = StandardTestDispatcher()
    private lateinit var vm: PanalViewModel

    private val solicitudes = mockk<SolicitudesApi>()
    private val usuarios = mockk<UsuariosApi>()
    private val clima = mockk<WeatherApi>()

    private val dto = TicketDto(
        1L,
        "Problema POS",
        "Terminal sin conexion",
        "Soporte",
        "Alta",
        "NEW",
        "Sucursal Centro",
        null
    )

    @Before
    fun preparar() {
        Dispatchers.setMain(dispatcher)

        mockkConstructor(PanalRepository::class)
        coEvery {
            anyConstructed<PanalRepository>().loadLocal()
        } returns emptyList()

        coEvery {
            anyConstructed<PanalRepository>().saveLocal(any())
        } just Runs

        mockkObject(ApiFactory)

        every { ApiFactory.solicitudes } returns solicitudes
        every { ApiFactory.usuarios } returns usuarios
        every { ApiFactory.weather } returns clima

        coEvery { solicitudes.getAll() } returns listOf(dto)
        coEvery { usuarios.getAll() } returns emptyList()

        coEvery {
            clima.current(any(), any(), any())
        } returns WeatherResponse(CurrentWeather(20.0, 5.0))

        coEvery {
            solicitudes.create(any())
        } returns dto.copy(id = 2L)

        coEvery {
            solicitudes.update(any(), any())
        } returns dto.copy(status = "RESOLVED")

        coEvery {
            solicitudes.delete(any())
        } just Runs

        vm = PanalViewModel(mockk<Application>(relaxed = true))
        dispatcher.scheduler.advanceUntilIdle()
    }

    @After
    fun limpiar() {
        unmockkAll()
        Dispatchers.resetMain()
    }

    @Test
    fun sincronizacionCorrecta() {
        assertTrue(vm.online)
        assertFalse(vm.loading)
        assertNull(vm.error)
        assertEquals(1, vm.tickets.size)
        assertNotNull(vm.weather)
    }

    @Test
    fun operadorNoPuedeCrear() {
        vm.role = Role.OPERATOR
        vm.create("Problema", "Descripcion valida", "Soporte", "Alta")

        assertEquals(
            "Solo el solicitante puede crear solicitudes",
            vm.lastMessage
        )
    }

    @Test
    fun solicitantePuedeCrear() {
        vm.role = Role.REQUESTER
        vm.create("Problema", "Descripcion valida", "Soporte", "Alta")
        dispatcher.scheduler.advanceUntilIdle()

        assertEquals(2, vm.tickets.size)
        assertTrue(vm.online)
    }

    @Test
    fun crearSinConexion() {
        coEvery {
            solicitudes.create(any())
        } throws RuntimeException("Sin conexion")

        vm.role = Role.REQUESTER
        vm.create("Problema", "Descripcion valida", "Soporte", "Alta")
        dispatcher.scheduler.advanceUntilIdle()

        assertFalse(vm.online)
        assertTrue(vm.tickets.first().id < 0)
        assertEquals(
            "Solicitud guardada localmente",
            vm.lastMessage
        )
    }

    @Test
    fun solicitanteNoPuedeActualizar() {
        vm.role = Role.REQUESTER
        vm.update(vm.tickets.first(), Status.RESOLVED, "Prueba")

        assertEquals(
            "El solicitante no puede modificar solicitudes",
            vm.lastMessage
        )
    }

    @Test
    fun operadorPuedeActualizar() {
        vm.role = Role.OPERATOR
        vm.update(vm.tickets.first(), Status.RESOLVED, "Solucionado")
        dispatcher.scheduler.advanceUntilIdle()

        assertEquals(Status.RESOLVED, vm.tickets.first().status)
        assertTrue(vm.online)
    }

    @Test
    fun actualizarSinConexion() {
        coEvery {
            solicitudes.update(any(), any())
        } throws RuntimeException("Sin conexion")

        vm.role = Role.OPERATOR
        vm.update(vm.tickets.first(), Status.RESOLVED, "")
        dispatcher.scheduler.advanceUntilIdle()

        assertEquals(Status.RESOLVED, vm.tickets.first().status)
        assertFalse(vm.online)
    }

    @Test
    fun operadorNoPuedeEliminar() {
        vm.role = Role.OPERATOR
        vm.delete(vm.tickets.first())

        assertEquals(
            "Solo el supervisor puede eliminar solicitudes",
            vm.lastMessage
        )
    }

    @Test
    fun supervisorPuedeEliminar() {
        vm.role = Role.SUPERVISOR
        vm.delete(vm.tickets.first())
        dispatcher.scheduler.advanceUntilIdle()

        assertTrue(vm.tickets.isEmpty())
        assertNull(vm.selected)
    }

    @Test
    fun limpiarMensaje() {
        vm.consumeMessage()
        assertNull(vm.lastMessage)
    }

    @Test
    fun sincronizacionSinConexion() {
        coEvery {
            solicitudes.getAll()
        } throws RuntimeException("Sin conexion")

        vm.refresh()
        dispatcher.scheduler.advanceUntilIdle()

        assertFalse(vm.online)
        assertFalse(vm.loading)
        assertNotNull(vm.error)
    }
}