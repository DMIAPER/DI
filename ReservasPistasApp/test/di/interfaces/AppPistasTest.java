/**
 * Clase AppPistasTest
 * -------------------------------------------------------------------------------------
 * Clase de pruebas unitarias para verificar la funcionalidad completa de la aplicación
 * de gestión de pistas deportivas. Esta clase implementa un conjunto exhaustivo de pruebas
 * que validan la navegación, sistema de ayuda, diálogos y funcionalidades de cierre.
 *
 * Aspectos principales que se prueban:
 * - Navegación entre diferentes vistas usando CardLayout
 * - Funcionalidad del sistema de ayuda (JavaHelp)
 * - Comportamiento de diálogos modales
 * - Operaciones de cierre de la aplicación
 * 
 * @author DMIAPER (Diógenes Miaja Pérez)
 * @version 1.0.0
 * @since 17/05/2024
 */
package di.interfaces;

import static org.junit.Assert.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.util.concurrent.atomic.AtomicInteger;
import javax.swing.*;
import org.junit.Before;
import org.junit.Test;

public class AppPistasTest {

    // ========================================================================
    // ATRIBUTOS DE CLASE
    // ========================================================================
    
    /** Gestor de layout para la navegación entre vistas */
    private CardLayout cardLayout;
    
    /** Panel principal que contiene las diferentes vistas */
    private JPanel jpPrincipal;
    
    /** Indicador de intercepción del método de salida */
    private boolean salidaInterceptada;
    
    /** Instancia de la aplicación para pruebas */
    private AppPistasPrueba appPistas;

    // ========================================================================
    // CLASES INTERNAS
    // ========================================================================
    
    /**
     * Clase interna que extiende AppPistas para interceptar el método de salida
     * y facilitar las pruebas de cierre de la aplicación.
     */
    private class AppPistasPrueba extends AppPistas {
        @Override
        protected void salir() {
            salidaInterceptada = true;
        }
    }

    // ========================================================================
    // CONFIGURACIÓN DE PRUEBAS
    // ========================================================================
    
    /**
     * Configura el entorno de pruebas antes de cada test.
     * Inicializa una nueva instancia de la aplicación y prepara
     * los componentes necesarios para las pruebas.
     */
    @Before
    public void setUp() {
        appPistas = new AppPistasPrueba();
        salidaInterceptada = false;
        cardLayout = (CardLayout) appPistas.getJpPrincipal().getLayout();
        jpPrincipal = appPistas.getJpPrincipal();
    }

    // ========================================================================
    // PRUEBAS DE NAVEGACIÓN
    // ========================================================================
    
    /**
     * Verifica que la aplicación inicie en la vista correcta.
     */
    @Test
    public void testVistaInicial() {
        assertTrue("La vista inicial debería ser 'vistaInicio'", 
                 isPanelVisible("vistaInicio"));
    }
    
    /**
     * Verifica la navegación a la vista de pádel desde el menú.
     */
    @Test
    public void testCambioAVistaPadelDesdeMenuItem() {
        appPistas.getJmiReservas().doClick();
        assertTrue("Debería mostrarse 'vistaPadel' al pulsar JmiReservas",
                 isPanelVisible("vistaPadel"));
    }
    
    /**
     * Verifica la navegación a la vista de condiciones desde el menú.
     */
    @Test
    public void testCambioAVistaCondicionesDesdeMenuItem() {
        appPistas.getJmiCondiciones().doClick();
        assertTrue("Debería mostrarse 'vistaCondiciones' al pulsar JmiCondiciones",
                 isPanelVisible("vistaCondiciones"));
    }
    
    /**
     * Verifica el retorno a la vista inicial desde el menú.
     */
    @Test
    public void testCambioAVistaInicioDesdeMenuItem() {
        appPistas.getJmiCondiciones().doClick();
        appPistas.getJmiInicio().doClick();
        assertTrue("Debería mostrarse 'vistaInicio' al pulsar JmiInicio",
                 isPanelVisible("vistaInicio"));
    }
    
    /**
     * Verifica la navegación a la vista de pádel desde el botón reservar.
     */
    @Test
    public void testCambioAVistaPadelDesdeBotonReservar() {
        appPistas.getBtnReservar().doClick();
        assertTrue("Debería mostrarse 'vistaPadel' al pulsar BtnReservar",
                 isPanelVisible("vistaPadel"));
    }
    
    /**
     * Verifica la navegación a la vista de condiciones desde el botón.
     */
    @Test
    public void testCambioAVistaCondicionesDesdeBotonCondiciones() {
        appPistas.getBtnCondiciones().doClick();
        assertTrue("Debería mostrarse 'vistaCondiciones' al pulsar BtnCondiciones",
                 isPanelVisible("vistaCondiciones"));
    }
    
    /**
     * Verifica el funcionamiento del botón volver desde condiciones.
     */
    @Test
    public void testBotonVolverCondiciones() {
        appPistas.getJmiCondiciones().doClick();
        appPistas.getBtnVolverCondiciones().doClick();
        assertTrue("Debería volver a 'vistaInicio' al pulsar BtnVolverCondiciones",
                 isPanelVisible("vistaInicio"));
    }
    
    /**
     * Verifica el funcionamiento del botón volver desde reservas.
     */
    @Test
    public void testBotonVolverReserva() {
        appPistas.getJmiReservas().doClick();
        appPistas.getBtnVolverReserva().doClick();
        assertTrue("Debería volver a 'vistaInicio' al pulsar BtnVolverReserva",
                 isPanelVisible("vistaInicio"));
    }

    // ========================================================================
    // PRUEBAS DEL SISTEMA DE AYUDA
    // ========================================================================
    
    /**
     * Verifica la apertura del sistema de ayuda desde el menú.
     */
    @Test
    public void testAyudaDesdeMenuItem() {
        int ventanasAntes = Window.getWindows().length;
        appPistas.getJmiAyuda().doClick();
        
        try { Thread.sleep(500); } catch (InterruptedException _) {}
        
        int ventanasDespues = Window.getWindows().length;
        assertTrue("Debería abrirse una ventana de ayuda al pulsar JmiAyuda",
                 ventanasDespues > ventanasAntes);
        
        cerrarVentanasAyuda();
    }
    
    /**
     * Verifica la apertura del sistema de ayuda mediante la tecla F1.
     */
    @Test
    public void testAyudaDesdeTeclaF1() throws Exception {
        AtomicInteger ventanasAntes = new AtomicInteger();

        SwingUtilities.invokeAndWait(() -> {
            appPistas.setVisible(true);
            appPistas.getRootPane().requestFocusInWindow();
            ventanasAntes.set(Window.getWindows().length);
        });

        SwingUtilities.invokeLater(() -> appPistas.getRootPane().dispatchEvent(new KeyEvent(
            appPistas.getRootPane(),
            KeyEvent.KEY_PRESSED,
            System.currentTimeMillis(),
            0,
            KeyEvent.VK_F1,
            KeyEvent.CHAR_UNDEFINED
        )));

        long startTime = System.currentTimeMillis();
        while (System.currentTimeMillis() - startTime < 3000) {
            if (Window.getWindows().length > ventanasAntes.get()) {
                break;
            }
            Thread.sleep(100);
        }

        int ventanasDespues = Window.getWindows().length;
        assertTrue("Debería abrirse la ventana de ayuda con F1", 
                  ventanasDespues > ventanasAntes.get());

        cerrarVentanasAyuda();
    }

    // ========================================================================
    // PRUEBAS DE CIERRE DE APLICACIÓN
    // ========================================================================
    
    /**
     * Verifica el cierre de la aplicación desde el botón.
     */
    @Test
    public void testBotonSalirActivaCierre() {
        appPistas.getBtnCerrar().doClick();
        assertTrue("Se debería haber intentado salir desde el botón", salidaInterceptada);
    }

    /**
     * Verifica el cierre de la aplicación desde el menú.
     */
    @Test
    public void testMenuItemSalirActivaCierre() {
        appPistas.getJmiSalir().doClick();
        assertTrue("Se debería haber intentado salir desde el menú", salidaInterceptada);
    }

    // ========================================================================
    // PRUEBAS DE DIÁLOGOS
    // ========================================================================
    
    /**
     * Verifica la correcta apertura del diálogo de reserva.
     */
    @Test
    public void testAperturaJDialogReserva() throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            appPistas.setVisible(true);
            appPistas.getRootPane().requestFocusInWindow();
        });

        final JDialog[] dialogoReserva = {null};
        final int MAX_ESPERA = 5000;
        long tiempoInicio = System.currentTimeMillis();

        SwingUtilities.invokeLater(() -> appPistas.getBtnFormulario().doClick());

        while (System.currentTimeMillis() - tiempoInicio < MAX_ESPERA && dialogoReserva[0] == null) {
            SwingUtilities.invokeAndWait(() -> {
                for (Window window : Window.getWindows()) {
                    if (window instanceof ReservaPistas && window.isVisible()) {
                        dialogoReserva[0] = (JDialog) window;
                    }
                }
            });
            Thread.sleep(200);
        }

        assertNotNull("El formulario de reserva (JDialog) no se abrió", dialogoReserva[0]);
        assertTrue("El JDialog está vacío o sin componentes visibles",
                   dialogoReserva[0].getContentPane().getComponentCount() > 0);

        SwingUtilities.invokeLater(() -> dialogoReserva[0].dispose());
        Thread.sleep(500);
    }

    // ========================================================================
    // MÉTODOS AUXILIARES
    // ========================================================================
    
    /**
     * Verifica si un panel específico está visible.
     * @param cardName Nombre del panel a verificar
     * @return true si el panel está visible
     */
    private boolean isPanelVisible(String cardName) {
        for (Component comp : jpPrincipal.getComponents()) {
            if (comp.isVisible()) {
                return cardName.equals(getCardNameForComponent(comp));
            }
        }
        return false;
    }
    
    /**
     * Obtiene el nombre de la card asociada a un componente.
     * @param comp Componente a verificar
     * @return Nombre de la card o cadena vacía si no coincide
     */
    private String getCardNameForComponent(Component comp) {
        if (comp == appPistas.getjPInicio()) return "vistaInicio";
        if (comp == appPistas.getjPPadel()) return "vistaPadel";
        if (comp == appPistas.getjPCondiciones()) return "vistaCondiciones";
        return "";
    }
    
    /**
     * Cierra todas las ventanas de ayuda abiertas.
     * Se utiliza para limpiar el entorno después de las pruebas.
     */
    private void cerrarVentanasAyuda() {
        for (Window w : Window.getWindows()) {
            if (w != appPistas && w.isVisible()) {
                w.dispose();
            }
        }
    }
}