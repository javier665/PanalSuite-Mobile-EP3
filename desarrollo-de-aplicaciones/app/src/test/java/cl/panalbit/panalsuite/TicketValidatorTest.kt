package cl.panalbit.panalsuite
import cl.panalbit.panalsuite.domain.TicketValidator
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TicketValidatorTest {
 @Test fun tituloCortoFalla(){ assertFalse(TicketValidator.isTitleValid("abc")) }
 @Test fun tituloValidoPasa(){ assertTrue(TicketValidator.isTitleValid("POS sin red")) }
 @Test fun descripcionCortaFalla(){ assertFalse(TicketValidator.isDescriptionValid("corto")) }
 @Test fun descripcionValidaPasa(){ assertTrue(TicketValidator.isDescriptionValid("El terminal perdió conexión")) }
 @Test fun formularioCompletoPasa(){ assertTrue(TicketValidator.isValid("Problema POS","El terminal perdió conexión")) }
@Test
fun formularioConTituloInvalidoFalla() {
    assertFalse(TicketValidator.isValid("abc", "Descripcion correcta"))
}

@Test
fun formularioConDescripcionInvalidaFalla() {
    assertFalse(TicketValidator.isValid("Problema POS", "corto"))
}
}
