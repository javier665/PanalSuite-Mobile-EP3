package cl.panalbit.panalsuite

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import cl.panalbit.panalsuite.ui.screens.CreateTicketScreen
import org.junit.Rule
import org.junit.Test
import org.junit.Assert.*
import org.junit.runner.RunWith
import androidx.test.ext.junit.runners.AndroidJUnit4


@RunWith(AndroidJUnit4::class)

class CreateTicketScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private fun abrirPantalla(
        onCreate: (String, String, String, String) -> Unit =
            { _, _, _, _ -> }
    ) {
        composeTestRule.setContent {
            MaterialTheme {
                CreateTicketScreen(onCreate = onCreate)
            }
        }
    }

    private fun completarFormulario() {
        composeTestRule
            .onNodeWithText("TÃ­tulo *")
            .performTextInput("Problema POS")

        composeTestRule
            .onNodeWithText("DescripciÃ³n *")
            .performTextInput("Terminal sin conexion")
    }

    @Test
    fun pantallaMuestraTitulo() {
        abrirPantalla()

        composeTestRule
            .onNodeWithText("Nueva solicitud")
            .assertIsDisplayed()
    }

    @Test
    fun formularioVacioDeshabilitaEnvio() {
        abrirPantalla()

        composeTestRule
            .onNodeWithText("Enviar solicitud")
            .performScrollTo()
            .assertIsNotEnabled()
    }

    @Test
    fun formularioValidoHabilitaEnvio() {
        abrirPantalla()
        completarFormulario()

        composeTestRule
            .onNodeWithText("Enviar solicitud")
            .performScrollTo()
            .assertIsEnabled()
    }

    @Test
    fun permiteCambiarCategoria() {
        abrirPantalla()

        composeTestRule
            .onNodeWithText("Operaciones")
            .performScrollTo()
            .performClick()
            .assertIsSelected()
    }

    @Test
    fun permiteCambiarPrioridad() {
        abrirPantalla()

        composeTestRule
            .onNodeWithText("Alta")
            .performScrollTo()
            .performClick()
            .assertIsSelected()
    }

    @Test
    fun enviaSolicitudYLimpiaFormulario() {
        var resultado: List<String>? = null

        abrirPantalla { titulo, descripcion, categoria, prioridad ->
            resultado = listOf(
                titulo,
                descripcion,
                categoria,
                prioridad
            )
        }

        completarFormulario()

        composeTestRule
            .onNodeWithText("Operaciones")
            .performScrollTo()
            .performClick()

        composeTestRule
            .onNodeWithText("Alta")
            .performScrollTo()
            .performClick()

        composeTestRule
            .onNodeWithText("Enviar solicitud")
            .performScrollTo()
            .performClick()

        composeTestRule.runOnIdle {
            assertEquals(
                listOf(
                    "Problema POS",
                    "Terminal sin conexion",
                    "Operaciones",
                    "Alta"
                ),
                resultado
            )
        }

        composeTestRule
            .onNodeWithText("Enviar solicitud")
            .assertIsNotEnabled()
    }
}
