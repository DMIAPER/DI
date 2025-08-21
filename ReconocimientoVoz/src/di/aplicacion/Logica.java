/**
 * Clase Logica
 * 
 * Esta clase contiene la lógica principal para el reconocimiento de voz 
 * utilizando la librería Vosk. Se encarga de iniciar y detener el hilo 
 * que escucha comandos de voz y ejecuta acciones en consecuencia.
 * 
 * Comandos reconocidos:
 * - abrir: Abre el navegador Microsoft Edge.
 * - chrome: Abre el navegador Google Chrome.
 * - salir: Cierra la aplicación.
 * 
 * @author DMIAPER (Diógenes Miaja Pérez)
 * @version 1.0.0
 * @since 20/05/2025
 */
package di.aplicacion;

import org.vosk.LibVosk;
import org.vosk.Model;
import org.vosk.Recognizer;
import org.vosk.LogLevel;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.sound.sampled.LineUnavailableException;

public class Logica {
    
    // Hilo para el conocimiento
    private Thread hilo;
    // Varialbe de control
    private volatile boolean running = false;

    /**
     * Métdodo para inicar el reconocimiento de voz. Se iniciará un hilo que estara a la
     * eschuca hasta que el usuario lo finalice.".
     */
    public void iniciarReconocimiento() {
        // Se comprueba que el hilo ya está ejecutado para evitar múltiples instancias
        // Si ya esta ejecutado
        if (hilo != null && hilo.isAlive()) {
            // Se muestra por pantalla la ejecución y se finalia el método
            System.out.println("El reconocimiento ya está en marcha.");
            return;
        }
        
        // Se intancia un nuevo hilo dond se ejecutará el conocimiento de voz
        hilo = new Thread(() -> {
            // Se controla las excepciones
            try {
                // Configura el nivel de logs de Vosk
                LibVosk.setLogLevel(LogLevel.WARNINGS);

                // Carga el modelo de idioma
                Model model = new Model("src/di/modelo/vosk-model-small-es-0.42");

                // Inicializa el reconocedor de voz con el modelo
                Recognizer recognizer = new Recognizer(model, 16000);

                // Inicializa el micrófono
                Microfono microfono = new Microfono();
                // Inciamosla escucha
                microfono.abrir();
                // Se establce la variable en true
                running = true;
                // Se muestra por pantalla que ha iniciado la escucha
                System.out.println("Inicio del reconocimiento de voz...");

                // Bucle de escucha activa
                while (running) {
                    // Se almacena en un bufer la escriturla del audio.
                    byte[] buffer = microfono.leerAudio();
                    
                    // Si se ha reconocido una palabra o frase
                    if (recognizer.acceptWaveForm(buffer, buffer.length)) {
                        // Se obtiene el resultado en un String
                        String resultado = recognizer.getResult();
                        // Se muestra el mensaje por pantalla
                        System.out.println("Reconocido: " + resultado);
                        // Si coincide con los siguientes casos se realiza una acción
                        if (resultado.contains("microsoft")) {
                            Runtime.getRuntime().exec("cmd /c start msedge");
                        } else if (resultado.contains("google")) {
                            Runtime.getRuntime().exec("cmd /c start chrome");
                        } else if (resultado.contains("salir")) {
                            System.exit(0);
                        }
                    }
                }

                // Cierre de recursos
                microfono.cerrar();
                recognizer.close();
                model.close();
                System.out.println("Reconocimiento detenido.");

            // Caso de error 
            } catch (IOException e) {
                e.printStackTrace();
            } catch (LineUnavailableException ex) {
                Logger.getLogger(Logica.class.getName()).log(Level.SEVERE, null, ex);
            }
        });
        
        // Incializa la ejecución del hilo
        hilo.start();
    }

    /**
     * Detiene el reconocimiento de voz estableciendo la bandera de control en falso.
     * Luego espera a que el hilo termine su ejecución limpiamente.
     */
    public void detenerReconocimiento() {
        // Se instancia la variable auxiliar en false
        running = false;
        // Si ha un hilo ejecutado
        if (hilo != null) {
            // Se controlan los errores
            try {
                // Se espera a que el hilo finaliza antes de continuar.
                // Así se evitan que queden procesos pendientes de ejecutarse.
                hilo.join();
            // Se controlar los errores    
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
    
}