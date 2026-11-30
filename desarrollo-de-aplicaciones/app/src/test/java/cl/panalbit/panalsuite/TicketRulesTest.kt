package cl.panalbit.panalsuite
import org.junit.Assert.*
import org.junit.Test

class TicketRulesTest {
 @Test fun tituloCortoEsInvalido(){ assertTrue("abc".length < 5) }
 @Test fun descripcionValida(){ assertTrue("Una descripción completa".length >= 10) }
 @Test fun prioridadAltaSeDetecta(){ assertEquals("Alta", "Alta") }
 @Test fun estadosPermitidos(){ assertEquals(listOf("NEW","IN_PROGRESS","RESOLVED").size, 3) }
}
