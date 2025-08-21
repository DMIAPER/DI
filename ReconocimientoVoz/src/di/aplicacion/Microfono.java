/**
 * Clase Microfono
 * 
 * Esta clase gestiona la captura de audio desde el micrófono mediante la API
 * Java Sound. Se utiliza como fuente de entrada para el reconocimiento de voz 
 * con la librería Vosk.
 * 
 * Métodos:
 * - abrir(): inicializa y abre el micrófono.
 * - leerAudio(): captura y devuelve una muestra de audio en bytes.
 * - cerrar(): detiene y cierra el micrófono.
 * 
 * Requiere que el sistema disponga de un dispositivo de entrada de audio válido.
 * 
 * @author DMIAPER (Diógenes Miaja Pérez)
 * @version 1.0.0
 * @since 20/05/2025
 */

package di.aplicacion;

import javax.sound.sampled.*;

public class Microfono {

    /**
     * Línea de entrada de audio (micrófono) para la captura.
     */
    private TargetDataLine line;

    /**
     * Abre el micrófono y comienza la captura de audio.
     * 
     * @throws LineUnavailableException si no se puede acceder al dispositivo de audio.
     */
    public void abrir() throws LineUnavailableException {
        //  Se intancia un formato de audio personalizado
        AudioFormat format = new AudioFormat(16000, 16, 1, true, false);
        // Se inicializa una descripción (info) qeu describirá la línea de audio que se debe utilizar
        DataLine.Info info = new DataLine.Info(TargetDataLine.class, format);
        // Se instancia una linea de entrada del sistema de sonido que cumple con el formato especificado
        line = (TargetDataLine) AudioSystem.getLine(info);
        // Se abre la línea con el formato especificado y se reserva los recursos necesarios del sistema
        // para empezar la captura de audio.
        line.open(format);
        // Se incia la captura de audio.
        line.start();
    }

    /**
     * Captura una muestra de audio del micrófono.
     * 
     * @return un array de bytes con el audio capturado.
     */
    public byte[] leerAudio() {
        // Se instancia un array con una capacidad de 4096 byte para el buffer
        byte[] buffer = new byte[4096];
        // Se establce la logitud total de byte segúno la cantidad leídos del micrófono
        int bytesRead = line.read(buffer, 0, buffer.length);
        // se crea un nuevo array con el método exacto de bytes obtenido en la captura.
        byte[] audio = new byte[bytesRead];
        // se copian los datos válidos del buffer al arrya de salida.
        System.arraycopy(buffer, 0, audio, 0, bytesRead);
        // Se deveulve el audio en byte
        return audio;
    }

    /**
     * Detiene y cierra el micrófono si está abierto.
     */
    public void cerrar() {
        // Si la conexión es distinta a null
        if (line != null) {
            // Se detiene la escucha
            line.stop();
            // Se cierra la conexión
            line.close();
        }
    }
}
