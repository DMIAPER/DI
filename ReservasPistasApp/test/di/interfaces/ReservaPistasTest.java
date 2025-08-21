/**
 * Clase ReservarPistasTest
 * ------------------------
 * Esta clase contiene las pruebas unitarias para la clase ReservaPistas que gestiona
 * el formulario de reserva de pistas deportivas.
 * ------------------------
 * @author DMIAPER (Diógenes Miaja Pérez)
 * @version 1.0.0
 * @since 17/05/2025
 */

package di.interfaces;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;
import java.awt.Window;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.lang.reflect.InvocationTargetException;
import java.util.Date;
import javax.swing.DefaultBoundedRangeModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JRadioButton;
import javax.swing.JSlider;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import org.openide.util.Exceptions;

/**
 * Clase de pruebas unitarias para la funcionalidad de reserva de pistas.
 * Verifica el correcto comportamiento de campos, botones y eventos en el
 * diálogo de reserva de pistas.
 */
@RunWith(MockitoJUnitRunner.class)
public class ReservaPistasTest {

    // Componentes principales de la prueba
    private ReservaPistas dialog;
    
    // Mock para simular la base de datos
    @Mock
    private GestionBBDD mockGestion;

    /**
     * Configuración inicial ejecutada antes de cada prueba.
     * Inicializa el diálogo de reserva y configura el mock de la base de datos.
     */
    @Before
    public void setUp() throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            dialog = new ReservaPistas(null, true);
            dialog.setGestion(mockGestion);
            dialog.setVisible(false);
        });
    }

    // ========================================================================
    // 1. PRUEBAS DE INICIALIZACIÓN DEL DIÁLOGO
    // ========================================================================

    /**
     * Verifica que el diálogo se crea e inicializa correctamente.
     */
    @Test
    public void testDialogoSeAbre() {
        assertNotNull("El diálogo no debería ser nulo", dialog);
        assertTrue("El diálogo debe estar creado", dialog.isDisplayable());
    }

    // ========================================================================
    // 2. PRUEBAS DEL CAMPO NOMBRE
    // ========================================================================

    @Test
    public void testSoloLetrasEnNombre() throws Exception {
        JTextField jtNombre = dialog.getJtNombre();
        rellenarCampo(jtNombre, "Diógenes Miaja");
        assertEquals("Diógenes Miaja", jtNombre.getText());
    }

    @Test
    public void testNoSePermitenNumerosEnNombre() throws Exception {
        JTextField jtNombre = dialog.getJtNombre();
        rellenarCampo(jtNombre, "Diógenes123");
        assertFalse("btnReservar no debería habilitarse con caracteres inválidos",
                    dialog.getJbReservar().isEnabled());
    }

    @Test
    public void testNombreMaximoDosPalabras() throws Exception {
        JTextField jtNombre = dialog.getJtNombre();
        jtNombre.setText("");

        String entrada = "Juan Carlos Pérez";
        for (char c : entrada.toCharArray()) {
            KeyEvent evento = new KeyEvent(jtNombre, KeyEvent.KEY_TYPED, System.currentTimeMillis(), 0, KeyEvent.VK_UNDEFINED, c);
            boolean[] consumido = {false};

            SwingUtilities.invokeAndWait(() -> {
                for (KeyListener listener : jtNombre.getKeyListeners()) {
                    listener.keyTyped(evento);
                }

                if (evento.isConsumed()) {
                    consumido[0] = true;
                } else {
                    jtNombre.setText(jtNombre.getText() + c);
                }
            });

            if (consumido[0] && c == ' ') {
                break;
            }
        }

        Thread.sleep(300);
        assertEquals("Juan Carlos", jtNombre.getText());
    }

    // ========================================================================
    // 3. PRUEBAS DEL CAMPO TELÉFONO
    // ========================================================================

    @Test
    public void testTelefonoSoloAcepta9Digitos() throws Exception {
        JTextField jtTelefono = dialog.getJtTelefono();
        rellenarCampo(jtTelefono, "6000000000");
        assertEquals("600000000", jtTelefono.getText());
    }

    @Test
    public void testTelefonoRechazaCaracteresNoNumericos() throws Exception {
        JTextField jtTelefono = dialog.getJtTelefono();
        rellenarCampo(jtTelefono, "600abc000");
        assertEquals("600000", jtTelefono.getText());
    }

    @Test
    public void testPrefijoTelefonicoCambiaSegunPais() throws Exception {
        JComboBox<String> cbPInternacional = dialog.getCbPInternacional();
        JLabel jlPInternacional = dialog.getJlPInternacional();

        SwingUtilities.invokeAndWait(() -> cbPInternacional.setSelectedItem("ES"));
        assertEquals("+34", jlPInternacional.getText());

        SwingUtilities.invokeAndWait(() -> cbPInternacional.setSelectedItem("FR"));
        assertEquals("+33", jlPInternacional.getText());
    }

    // ========================================================================
    // 4. PRUEBAS DE PARTIDO ABIERTO
    // ========================================================================

    @Test
    public void testHabilitacionPlazasAlMarcarPartidoAbierto() {
        try {
            JRadioButton jrPartidoAbierto = dialog.getJrPartidoAbierto();
            JSlider jsNumJugadores = dialog.getJsNumJugadores();

            SwingUtilities.invokeAndWait(() -> {
                jrPartidoAbierto.setSelected(true);
                for (var listener : jrPartidoAbierto.getActionListeners()) {
                    listener.actionPerformed(new ActionEvent(jrPartidoAbierto, ActionEvent.ACTION_PERFORMED, "test"));
                }
            });

            assertTrue(jsNumJugadores.isEnabled());
        } catch (InterruptedException | InvocationTargetException ex) {
            Exceptions.printStackTrace(ex);
        }
    }

    @Test
    public void testDeshabilitacionPlazasSiNoEsPartidoAbierto() {
        try {
            JRadioButton jrPartidoAbierto = dialog.getJrPartidoAbierto();
            JSlider jsNumJugadores = dialog.getJsNumJugadores();

            SwingUtilities.invokeAndWait(() -> {
                jrPartidoAbierto.setSelected(false);
                for (var listener : jrPartidoAbierto.getActionListeners()) {
                    listener.actionPerformed(new ActionEvent(jrPartidoAbierto, ActionEvent.ACTION_PERFORMED, "test"));
                }
            });

            assertFalse(jsNumJugadores.isEnabled());
        } catch (InterruptedException | InvocationTargetException ex) {
            Exceptions.printStackTrace(ex);
        }
    }

    // ========================================================================
    // 5. PRUEBAS DE TIPO DE PARTIDO
    // ========================================================================

    @Test
    public void testHabilitacionNivelSiEsAmistoso() {
        try {
            JRadioButton jrbAmistoso = dialog.getJrbAmistoso();
            JSlider jsNivelPartido = dialog.getJsNivelPartido();

            SwingUtilities.invokeAndWait(() -> {
                jrbAmistoso.setSelected(true);
                for (var listener : jrbAmistoso.getActionListeners()) {
                    listener.actionPerformed(new ActionEvent(dialog, ActionEvent.ACTION_PERFORMED, "amistoso"));
                }
            });

            assertTrue(jsNivelPartido.isEnabled());
        } catch (InterruptedException | InvocationTargetException ex) {
            Exceptions.printStackTrace(ex);
        }
    }

    @Test
    public void testDeshabilitacionNivelSiNoEsAmistoso() {
        try {
            JRadioButton jrbClase = dialog.getJrbClase();
            JSlider jsNivelPartido = dialog.getJsNivelPartido();

            SwingUtilities.invokeAndWait(() -> {
                jrbClase.setSelected(true);
                for (var listener : jrbClase.getActionListeners()) {
                    listener.actionPerformed(new ActionEvent(dialog, ActionEvent.ACTION_PERFORMED, "clase"));
                }
            });

            assertFalse(jsNivelPartido.isEnabled());
        } catch (InterruptedException | InvocationTargetException ex) {
            Exceptions.printStackTrace(ex);
        }
    }

    // ========================================================================
    // 6. PRUEBAS DEL PROCESO DE RESERVA
    // ========================================================================

    @Test
    public void testBtnReservarLlamaAGestionBBDDConDatosCompletos() throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            dialog.getJrbAmistoso().setSelected(true);
            for (ActionListener listener : dialog.getJrbAmistoso().getActionListeners()) {
                listener.actionPerformed(new ActionEvent(dialog.getJrbAmistoso(), ActionEvent.ACTION_PERFORMED, "test"));
            }
        });

        Thread.sleep(300);

        rellenarCampo(dialog.getJtNombre(), "Diógenes");
        rellenarCampo(dialog.getJtApellidos(), "Miaja Pérez");
        rellenarCampo(dialog.getJtTelefono(), "600000000");

        SwingUtilities.invokeAndWait(() -> {
            dialog.getCbPInternacional().setSelectedItem("ES");
            dialog.getJsFecha().setValue(new Date());
            dialog.getJsHoras().setValue("20:00 h");
            dialog.getJrPartidoAbierto().setSelected(true);
            dialog.getJsNumJugadores().setValue(2);
            dialog.getJsNivelPartido().setValue(1);
        });

        Thread.sleep(500);

        assertNull("No debería haber errores en el formulario", dialog.getValidationPanel().getProblem());

        JButton btnReservar = dialog.getJbReservar();
        assertNotNull("btnReservar no debería ser nulo", btnReservar);
        assertTrue("btnReservar debe estar habilitado", btnReservar.isEnabled());

        SwingUtilities.invokeAndWait(() -> {
            for (ActionListener listener : btnReservar.getActionListeners()) {
                listener.actionPerformed(new ActionEvent(btnReservar, ActionEvent.ACTION_PERFORMED, "test"));
            }
        });

        verify(mockGestion).guardarReserva(
            eq("Diógenes"),
            eq("Miaja Pérez"),
            eq("+34600000000"),
            any(Date.class),
            eq("20:00 h"),
            eq("Amistoso"),
            eq("Medio"),
            eq(true),
            eq(2)
        );
    }

    @Test
    public void testBtnReservarSinDatosNoLlamaGuardarReserva() throws Exception {
        JTextField jtNombre = dialog.getJtNombre();
        JTextField jtApellidos = dialog.getJtApellidos();
        JTextField jtTelefono = dialog.getJtTelefono();

        SwingUtilities.invokeAndWait(() -> {
            jtNombre.setText("");
            jtApellidos.setText("");
            jtTelefono.setText("");
        });

        JButton btnReservar = dialog.getJbReservar();
        SwingUtilities.invokeAndWait(btnReservar::doClick);

        verifyNoInteractions(mockGestion);
    }

    @Test
    public void testReservaExitosaCierraDialogo() throws Exception {
        rellenarCampo(dialog.getJtNombre(), "Diógenes");
        rellenarCampo(dialog.getJtApellidos(), "Miaja Pérez");
        rellenarCampo(dialog.getJtTelefono(), "600000000");

        SwingUtilities.invokeAndWait(() -> {
            dialog.getCbPInternacional().setSelectedItem("España");
            dialog.getJrbAmistoso().setSelected(true);
            dialog.getJrPartidoAbierto().setSelected(true);
            dialog.getJsNumJugadores().setValue(2);
        });

        Thread.sleep(500);

        JButton btnReservar = dialog.getJbReservar();
        SwingUtilities.invokeAndWait(btnReservar::doClick);

        Thread.sleep(500);

        assertFalse("El diálogo debe cerrarse tras hacer clic en Reservar", dialog.isVisible());
    }

    // ========================================================================
    // 7. PRUEBAS DE VALIDACIONES DE FECHA
    // ========================================================================

    @Test
    public void testFechaNoPuedeSerPasada() throws Exception {
        JSpinner jsFecha = dialog.getJsFecha();
        Date fechaPasada = new Date(System.currentTimeMillis() - 86400000);

        SwingUtilities.invokeAndWait(() -> jsFecha.setValue(fechaPasada));

        Thread.sleep(500);

        JButton btnReservar = dialog.getJbReservar();
        assertNotNull(btnReservar);
        assertFalse("btnReservar debe estar deshabilitado si la fecha es pasada", btnReservar.isEnabled());
    }

    // ========================================================================
    // 8. PRUEBAS DE ESTADO DEL BOTÓN RESERVAR
    // ========================================================================

    @Test
    public void testBotonReservarDeshabilitadoSiFaltanCampos() {
        JButton btnReservar = dialog.getJbReservar();
        assertNotNull(btnReservar);
        assertFalse("btnReservar debe iniciar deshabilitado", btnReservar.isEnabled());
    }

    @Test
    public void testBotonReservarHabilitadoSiTodoCorrecto() throws Exception {
        rellenaCamposObligatorios();

        JButton btnReservar = dialog.getJbReservar();
        assertNotNull(btnReservar);
        assertTrue("btnReservar debe estar habilitado con todos los campos válidos", btnReservar.isEnabled());
    }

    // ========================================================================
    // 9. PRUEBAS DE NAVEGACIÓN
    // ========================================================================

    @Test
    public void testBtnVolverMuestraVentanaPrincipal() throws Exception {
        JButton btnVolver = dialog.getJbVolverInicio();
        assertNotNull("btnVolver no debería ser nulo", btnVolver);
        assertTrue("btnVolver debe estar habilitado", btnVolver.isEnabled());

        SwingUtilities.invokeAndWait(btnVolver::doClick);

        Thread.sleep(500);

        assertFalse("El diálogo debe cerrarse tras pulsar 'Volver'", dialog.isVisible());

        boolean appVisible = false;
        for (Window window : Window.getWindows()) {
            if (window instanceof AppPistas && window.isVisible()) {
                appVisible = true;
                break;
            }
        }

        assertTrue("La ventana principal (AppPistas) debe mostrarse tras pulsar 'Volver'", appVisible);
    }

    // ========================================================================
    // MÉTODOS AUXILIARES
    // ========================================================================

    private void rellenarCampo(JTextField campo, String texto) throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            campo.setText("");

            for (char c : texto.toCharArray()) {
                KeyEvent evento = new KeyEvent(campo, KeyEvent.KEY_TYPED, System.currentTimeMillis(), 0, 0, c);
                for (KeyListener listener : campo.getKeyListeners()) {
                    listener.keyTyped(evento);
                }
                if (!evento.isConsumed()) {
                    campo.setText(campo.getText() + c);
                }
            }

            for (var listener : campo.getFocusListeners()) {
                listener.focusLost(new java.awt.event.FocusEvent(campo, java.awt.event.FocusEvent.FOCUS_LOST));
            }
        });

        Thread.sleep(200);
    }

    private void rellenaCamposObligatorios() throws Exception {
        rellenarCampo(dialog.getJtNombre(), "Diógenes");
        rellenarCampo(dialog.getJtApellidos(), "Miaja Pérez");
        rellenarCampo(dialog.getJtTelefono(), "600000000");

        SwingUtilities.invokeAndWait(() -> {
            dialog.getCbPInternacional().setSelectedItem("España");
            dialog.getJsFecha().setValue(new Date());
            dialog.getJsHoras().setValue("20:00 h");
        });
    }

    /**
     * Test: Número de jugadores entre 1 y 3
     */
    @Test
    public void testSliderNumJugadoresLimites() {
        JSlider jsNumJugadores = dialog.getJsNumJugadores();
        DefaultBoundedRangeModel model = (DefaultBoundedRangeModel) jsNumJugadores.getModel();

        // Establecer valor mínimo permitido
        model.setValue(0);
        assertEquals("El valor mínimo debería ser ajustado a 1", 1, model.getValue());

        // Establecer valor máximo permitido
        model.setValue(4);
        assertEquals("El valor máximo debería ser ajustado a 3", 3, model.getValue());
    }
}