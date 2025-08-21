/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package di.interfaces;

import java.io.File;
import java.net.URL;
import javax.help.HelpBroker;
import javax.help.HelpSet;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JMenuItem;

/**
 *
 * @author dmiap
 */
public class Help {
   
    //Variables y objetos
    private String rutaBase; // Contendrá la ruta base para poder usarlo en diferentes equipos.
    private String rutaHelp; // Contendrá la ruta para obtener el help_set.hs
    private File fichero; // Para instanciar el fichero help_set.hs
    private URL hsURL; // El fichero se convertirá en una url
    private HelpSet helpSet; // Se instancia un Help_set.hs
    private HelpBroker helpBroker; // Se instanciará un broker, para poder llama a la ayuda.
    
    /**
     * Constructor de la clase.
     */
    public Help(){
        // Se instancia la ruta base
        this.rutaBase = System.getProperty("user.dir");
        // Se instancia la ruta del fichero help_set.hs
        this.rutaHelp = "\\src\\di\\ayuda\\help_set.hs";
        // Se controla mediante try-cacht, para controlar los errores.
        try{
            // Se instancia el fichero 
            this.fichero = new File (rutaBase+rutaHelp);
            // Se convierte en url
            this.hsURL = fichero.toURI().toURL();

            // Se instancia el HelpSet
            this.helpSet = new HelpSet(getClass().getClassLoader(), hsURL);
            // Se instancia el HelpBroker.
            this.helpBroker = helpSet.createHelpBroker();
        // En caso de error se mostrará un mensaje.
        }catch(Exception e){
            System.out.println("Error:-> "+e);
        }
    }
    
    /**
     * Método para ejecutar la ayuda en la ventana de pantalla principal
     * @param jmi se recibe el objeto del menú que llamará a la ayuda
     * @param jf se recibe el JFrame para poder utilziar el F1 y mostrar la ayuda de la ventana que esta ejecutado
     * @param ventana se recibe la ventana de ayuda que se debe de mostrar al abrirlo con F1
     */
    public void ayudaJFrame(JMenuItem jmi, JFrame jf, String ventana){
        // Pone ayuda a item de menu al pulsarlo y a F1 en ventana
        // Se activa el método para el item del menú
        helpBroker.enableHelpOnButton(jmi, "aplicacion", helpSet);
        //Con este método se habilita el botón F1 en la pantalla
        helpBroker.enableHelpKey(jf.getRootPane(), ventana, helpSet);
    }
    
    /**
     * Método para mostrar la ayuda mediante el botón F1 en el formulario de reservas de la aplicación.
     * @param jd se recibe el JDialog parqa poder utilizar el F1 y mostrar la ayuda de la ventana correspondiente
     * @param ventana se recibe la ventana de ayuda que se ha de mostrar.
     */
    public void ayudaJDialog(JDialog jd, String ventana){
        //Con este método se habilita el botón F1 en la pantalla
        helpBroker.enableHelpKey(jd.getRootPane(), ventana, helpSet);
    }
    
}
