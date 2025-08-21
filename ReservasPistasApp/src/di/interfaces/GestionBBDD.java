/**
 * Clase GestionBBDD
 * 
 * Esta clase simula la conexión al servidor o base de datos. En una aplicación real, 
 * aquí iría la lógica para guardar los datos en BBDD, pero en esta tarea lo usaremos 
 * como interfaz para probar con Mockito .
 *
 * - Características:
 *   - Recibe todos los campos del formulario.
 *   - Devuelve true si se llamó correctamente (en pruebas).
 *   - Se usa en las pruebas para verificar que el formulario envía correctamente los datos.
 */
package di.interfaces;

import java.util.Date;

public class GestionBBDD {

    /**
     * Método que simula el guardado de una reserva.
     * @param nombre Nombre del jugador
     * @param apellidos Apellidos del jugador
     * @param telefono Teléfono con prefijo internacional
     * @param fecha Fecha de reserva
     * @param horario Horario seleccionado
     * @param tipoPartido Tipo de partido: Clase, Liga o Amistoso
     * @param nivel Nivel del partido (solo si es amistoso)
     * @param partidoAbierto Indica si hay plazas libres
     * @param numPlazas Cantidad de jugadores (si partidoAbierto == true)
     * @return booleano simulando éxito en la reserva
     */
    public boolean guardarReserva(String nombre, String apellidos, String telefono,
                                   Date fecha, String horario, String tipoPartido,
                                   String nivel, boolean partidoAbierto, int numPlazas) {
        // Aquí iría la lógica de guardado real
        return true; // Simulamos que siempre funciona bien
    }
}

