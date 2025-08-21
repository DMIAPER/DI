/**
 * Clase AppPista
 *
 * Esta clase hereda de un JFrame y representa el entorno gráfico de la vista de inicio de la aplicación
 * para realizar las reservas de pistas de padel.
 *
 * @author DMIAPER (Diógenes Miaja Pérez)
 * @version 1.5.0
 * fecha 17/05/20205
 */
package di.interfaces;

import java.awt.CardLayout;
import java.awt.Component;
import java.awt.Container;
import java.util.Locale;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class AppPistas extends javax.swing.JFrame {
    
    // Se crea un CardLayout para gestionar los cambios de los paneles.
    private final CardLayout cardLayout = new CardLayout();
    
    //Texto maquetado con HTML de bienvenida
    private final String tBienvenida = "<html><body style='width: 400px; color:#333333;'>"
    + "<p style='text-align: justify;'>"
    + "Aquí podrás gestionar fácilmente tus reservas para nuestras pistas de <strong>pádel</strong>. "
    + "Consulta la disponibilidad, elige el tipo de partida <strong>(<em>clase</em>, <em>liga</em> o <em>amistoso</em>)</strong> y disfruta de nuestras instalaciones. "
    + "Recuerda revisar las <strong>condiciones de uso</strong> para garantizar una experiencia agradable para todos."
    + "</p>"
    + "</html>";
    
    // texto maquetado con HTML para las instrucciones
    private final String tInstrucciones = "<html> <body style='width: 320px; color:#333333;'>"
    + "<h3>Instrucciones para realizar la reserva:</h3>"
    + "<p style='text-align: justify;'>"
    + "Para reservar una pista de pádel, sigue estos pasos:"
    + "</p>"
    + "<ol>"
    + "    <li>Abre el formulario de reserva haciendo clic en el botón <strong>\"Reservar pistas\"</strong>.</li>"
    + "    <li>Completa todos los campos del formulario con la información requerida.</li>"
    + "    <li>Una vez enviado el formulario, recibirás una confirmación de la reserva.</li>"
    + "</ol>"
    + "<p><strong>Recuerda que hasta que no finalices el formulario no podrás realizar ninguna otra actividad.</strong></p>"
    + "</body></html>";
            
    //texto maaquetado HTML con las condiciones de uso
    private final String tCondiciones = "<html><body style='width: 450px; color:#333333; font-family: Roboto; text-align: justify;'>"
    + "<h1>Condiciones de Uso de las Pistas Deportivas</h1>"
    + "<h2>1. Acceso a las Pistas</h2>"
    + "<ul>"
    + "    <li>Las pistas están disponibles para menores y adultos.</li>"
    + "    <li>Es obligatorio realizar una reserva para poder usar las pistas.</li>"
    + "</ul>"
    + "<h2>2. Reservas</h2>"
    + "<ul>"
    + "    <li><strong>Duración de la reserva:</strong> Cada reserva tiene una duración de 1 hora y 30 minutos.</li>"
    + "    <li><strong>Horario disponible:</strong> Las pistas se pueden reservar de 17:00 a 21:30 horas.</li>"
    + "    <li><strong>Tipos de reserva:</strong></li>"
    + "    <ul>"
    + "        <li><strong>Clase:</strong> Uso exclusivo para entrenamiento o clases.</li>"
    + "        <li><strong>Liga:</strong> Partidos que forman parte de una liga organizada.</li>"
    + "        <li><strong>Amistoso:</strong> Partido informal entre amigos o jugadores interesados.</li>"
    + "    </ul>"
    + "</ul>"
    + "<h2>3. Partidos Amistosos Abiertos</h2>"
    + "<ul>"
    + "    <li>Para los partidos amistosos, el usuario deberá indicar si el partido es <strong>abierto</strong> o <strong>cerrado</strong>.</li>"
    + "    <ul>"
    + "        <li><strong>Abierto:</strong> Otros jugadores pueden apuntarse a este partido."
    + "            <ul>"
    + "                <li>En caso de ser abierto, se deberá especificar el número de plazas libres, entre <strong>1 y 3 plazas</strong> disponibles, para que otros jugadores puedan unirse.</li>"
    + "            </ul>"
    + "        </li>"
    + "        <li><strong>Cerrado:</strong> Solo los jugadores originalmente incluidos en la reserva pueden participar.</li>"
    + "    </ul>"
    + "</ul>"
    + "<h2>4. Normas Generales de Uso</h2>"
    + "<ul>"
    + "    <li>Todos los usuarios deben respetar las instalaciones, los tiempos reservados y las normas de conducta en las pistas.</li>"
    + "    <li>El uso del equipo deportivo propio o de la instalación debe ser cuidadoso y respetuoso. Cualquier daño causado por un mal uso podría derivar en una sanción.</li>"
    + "    <li>Los usuarios deben abandonar la pista puntualmente al final de su horario de reserva para permitir la entrada de los siguientes usuarios.</li>"
    + "</ul>"
    + "<h2>5. Sanciones</h2>"
    + "<ul>"
    + "    <li>Cualquier incumplimiento de las normas puede resultar en la pérdida del derecho a reserva o el uso de las instalaciones.</li>"
    + "</ul>"
    + "</body></html>";
    
    //variebles para almacenar la posición al pulsar con el puntero sobre la barra del menú 
    private int xMouse, yMouse;
    //variables que almacenan la posición de las diferentes imágenes cargadas.
    private final String iconCerrar = "../imagenes/x-clara.png";
    private final String imagenPadel = "../imagenes/imagen_padel.png";
    //Se instancia la clase Help que se ha desarrollado
    private Help help = new Help();
    
    //escalar imagen para icono cerrar
    private Icon getIcono (String ruta){
        return new ImageIcon(new ImageIcon(getClass().getResource(ruta))
                .getImage().getScaledInstance(30,30,0));
    }
  
    //fución para cerrar la aplicación 
    private void cerrarAplicacion(){
        // método para salir de la aplicación
        //Opciones que se mostrarán en los botones del JOptionPane
        Object[] opciones = {"Cancelar", "Salir"};
        //Mensaje que se muestra como advertencia.
        String mensaje = "¿Desea cerrar el programa?";
        
        //obtenenos la opción seleccionada por el usuario
        int seleccion = JOptionPane.showOptionDialog(jpPrincipal,
                mensaje,
                "Reserva de Pistas de Pádel",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.WARNING_MESSAGE,
                null,
                opciones,
                opciones[0]            
                ); 
        
        //si el usuario quiere finalizar la aplicación se mostrará un mensaje de despedida y se finaliza el programa
        if(seleccion == 1){
            JOptionPane.showMessageDialog(jpPrincipal, 
                    "¡Hasta pronto!",
                    "Cerrando apliacación",
                    JOptionPane.INFORMATION_MESSAGE);
            // Se llama al método para finalizar la aplicación
            salir();
        }
        //en caso que no quiera finalizar no se realiza nada y el programa sigue funcionando.
    }
    
    /** 
     * Encapsulamos la finalización del cierre de la aplicación para las pruebas.
     */
    protected void salir(){
        System.exit(0);
    }
       
    /**
     * Creates new form ResevarPistas
     */
    public AppPistas() {
        initComponents();
   
        //indicamos la posición en la patalla para el incio de la ventana.
        this.setLocation(250,50);
        
        // Se instancia la ventana de ayuda que se debe de mostrar cuando se pulse la tecla "F1".
        String ventanaAyuda = "ventana_principal";
        // Se llama al método que permite mostrar la ayuda a través del menú item, y de la tecla F1 para el JFrame
        help.ayudaJFrame(jmiAyuda, this, ventanaAyuda);
        
                
        // se agrega el CardLayout al JPanel principal para poder cambiar intercambiar
        // entre los diferentes jpanel.
        jpPrincipal.setLayout(cardLayout);
        
        // Se agregan los paneles dentro del panel principal.
        jpPrincipal.add(jPInicio, "vistaInicio");
        jpPrincipal.add(jPPadel, "vistaPadel");
        jpPrincipal.add(jPCondiciones, "vistaCondiciones");
        // Se indica que muestre la vistaInicio al iniciar la aplicación.
        cardLayout.show(jpPrincipal, "vistaInicio"); 

    }
    
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jpPrincipal = new javax.swing.JPanel();
        jPInicio = new javax.swing.JPanel();
        comImagesBackground1 = new imgenbackgroundbean.ComImagesBackground();
        jPCabecera1 = new javax.swing.JPanel();
        escudoAlmendralejo3 = new javax.swing.JLabel();
        jLTituloCabecera3 = new javax.swing.JLabel();
        iconoJugador3 = new javax.swing.JLabel();
        jSeparador6 = new javax.swing.JSeparator();
        jLTBienvenida = new javax.swing.JLabel();
        btnReservar = new javax.swing.JButton();
        btnCondiciones = new javax.swing.JButton();
        btnCerrar = new javax.swing.JButton();
        jPPadel = new javax.swing.JPanel();
        jPCabecera2 = new javax.swing.JPanel();
        escudoAlmendralejo2 = new javax.swing.JLabel();
        jLTituloCabecera2 = new javax.swing.JLabel();
        iconoJugador2 = new javax.swing.JLabel();
        jSeparador3 = new javax.swing.JSeparator();
        btnVolverReserva = new javax.swing.JButton();
        jlIntrucciones = new javax.swing.JLabel();
        btnFormulario = new javax.swing.JButton();
        jSeparador4 = new javax.swing.JSeparator();
        jLImagen = new javax.swing.JLabel();
        jPCondiciones = new javax.swing.JPanel();
        jPCabecera3 = new javax.swing.JPanel();
        escudoAlmendralejo4 = new javax.swing.JLabel();
        jLTituloCabecera4 = new javax.swing.JLabel();
        iconoJugador4 = new javax.swing.JLabel();
        jSeparador7 = new javax.swing.JSeparator();
        jScrollPanel = new javax.swing.JScrollPane();
        jLabel3 = new javax.swing.JLabel();
        jSeparador5 = new javax.swing.JSeparator();
        btnVolverCondiciones = new javax.swing.JButton();
        jMenuBarra = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        jmiInicio = new javax.swing.JMenuItem();
        jmiReservas = new javax.swing.JMenuItem();
        jmiCondiciones = new javax.swing.JMenuItem();
        jmiAyuda = new javax.swing.JMenuItem();
        jmiSalir = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setLocationByPlatform(true);
        setUndecorated(true);
        setResizable(false);

        jPInicio.setBackground(new java.awt.Color(255, 255, 255));
        jPInicio.setName("jPInicio"); // NOI18N

        comImagesBackground1.setBackground(new java.awt.Color(255, 255, 255));
        comImagesBackground1.setImagesBackground(new imgenbackgroundbean.ImagesBackground(new java.io.File("C:\\00-PROGRAMACION\\DI\\Tarea01\\ReservasPistasApp\\src\\di\\imagenes\\icono_padel.png"), 1.0f,new java.io.File("C:\\00-PROGRAMACION\\DI\\Tarea01\\ReservasPistasApp\\src\\di\\imagenes\\icono.png"), 1.0f));

        javax.swing.GroupLayout comImagesBackground1Layout = new javax.swing.GroupLayout(comImagesBackground1);
        comImagesBackground1.setLayout(comImagesBackground1Layout);
        comImagesBackground1Layout.setHorizontalGroup(
            comImagesBackground1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 337, Short.MAX_VALUE)
        );
        comImagesBackground1Layout.setVerticalGroup(
            comImagesBackground1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jPCabecera1.setBackground(new java.awt.Color(183, 28, 28));

        escudoAlmendralejo3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/di/imagenes/EscudoAlmendralejo.png"))); // NOI18N

        jLTituloCabecera3.setFont(new java.awt.Font("Roboto", 1, 20)); // NOI18N
        jLTituloCabecera3.setForeground(new java.awt.Color(255, 255, 255));
        jLTituloCabecera3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLTituloCabecera3.setText("¡BIENVENIDOS A LA APLICACIÓN DE RESERVA DE PISTAS DE PÁDEL!");

        iconoJugador3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/di/imagenes/logo_tenis.png"))); // NOI18N
        iconoJugador3.setText("jLabel1");

        jSeparador6.setBackground(new java.awt.Color(51, 51, 51));
        jSeparador6.setForeground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout jPCabecera1Layout = new javax.swing.GroupLayout(jPCabecera1);
        jPCabecera1.setLayout(jPCabecera1Layout);
        jPCabecera1Layout.setHorizontalGroup(
            jPCabecera1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSeparador6)
            .addGroup(jPCabecera1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPCabecera1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLTituloCabecera3, javax.swing.GroupLayout.DEFAULT_SIZE, 634, Short.MAX_VALUE)
                    .addGroup(jPCabecera1Layout.createSequentialGroup()
                        .addComponent(escudoAlmendralejo3)
                        .addGap(104, 104, 104)
                        .addComponent(iconoJugador3, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPCabecera1Layout.setVerticalGroup(
            jPCabecera1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPCabecera1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPCabecera1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(escudoAlmendralejo3)
                    .addComponent(iconoJugador3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jSeparador6, javax.swing.GroupLayout.PREFERRED_SIZE, 6, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLTituloCabecera3)
                .addContainerGap(7, Short.MAX_VALUE))
        );

        jLTBienvenida.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLTBienvenida.setText(tBienvenida);
        jLTBienvenida.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        btnReservar.setBackground(new java.awt.Color(183, 28, 28));
        btnReservar.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        btnReservar.setForeground(new java.awt.Color(255, 255, 255));
        btnReservar.setText("Reservar Pistas");
        btnReservar.setToolTipText("Ventana con la información para reservar las pistas");
        btnReservar.setBorderPainted(false);
        btnReservar.setName("btnReservar"); // NOI18N
        btnReservar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReservarActionPerformed(evt);
            }
        });

        btnCondiciones.setBackground(new java.awt.Color(183, 28, 28));
        btnCondiciones.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        btnCondiciones.setForeground(new java.awt.Color(255, 255, 255));
        btnCondiciones.setText("Condiciones de Uso");
        btnCondiciones.setToolTipText("Condiciones y Normas de uso de las pistas de Pádel");
        btnCondiciones.setBorderPainted(false);
        btnCondiciones.setName("btnCondiciones"); // NOI18N
        btnCondiciones.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCondicionesActionPerformed(evt);
            }
        });

        btnCerrar.setBackground(new java.awt.Color(183, 28, 28));
        btnCerrar.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        btnCerrar.setForeground(new java.awt.Color(255, 255, 255));
        btnCerrar.setText("Cerrar Aplicación");
        btnCerrar.setToolTipText("Se finaliza la Aplicación");
        btnCerrar.setBorderPainted(false);
        btnCerrar.setName("btnCerrar"); // NOI18N
        btnCerrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCerrarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPInicioLayout = new javax.swing.GroupLayout(jPInicio);
        jPInicio.setLayout(jPInicioLayout);
        jPInicioLayout.setHorizontalGroup(
            jPInicioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPCabecera1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPInicioLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(comImagesBackground1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(51, 51, 51)
                .addGroup(jPInicioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnReservar, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCondiciones)
                    .addComponent(btnCerrar, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(22, 22, 22))
            .addGroup(jPInicioLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLTBienvenida, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(24, 24, 24))
        );
        jPInicioLayout.setVerticalGroup(
            jPInicioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPInicioLayout.createSequentialGroup()
                .addComponent(jPCabecera1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLTBienvenida, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPInicioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPInicioLayout.createSequentialGroup()
                        .addGap(69, 69, 69)
                        .addComponent(btnReservar)
                        .addGap(18, 18, 18)
                        .addComponent(btnCondiciones)
                        .addGap(18, 18, 18)
                        .addComponent(btnCerrar))
                    .addGroup(jPInicioLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(comImagesBackground1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap(50, Short.MAX_VALUE))
        );

        jPPadel.setBackground(new java.awt.Color(255, 255, 255));
        jPPadel.setName("jPPadel"); // NOI18N

        jPCabecera2.setBackground(new java.awt.Color(183, 28, 28));

        escudoAlmendralejo2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/di/imagenes/EscudoAlmendralejo.png"))); // NOI18N

        jLTituloCabecera2.setFont(new java.awt.Font("Roboto", 1, 20)); // NOI18N
        jLTituloCabecera2.setForeground(new java.awt.Color(255, 255, 255));
        jLTituloCabecera2.setText("PISTAS DE PADEL CON PAREDES DE METACRILATO");

        iconoJugador2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/di/imagenes/logo_tenis.png"))); // NOI18N
        iconoJugador2.setText("jLabel1");

        jSeparador3.setBackground(new java.awt.Color(51, 51, 51));
        jSeparador3.setForeground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout jPCabecera2Layout = new javax.swing.GroupLayout(jPCabecera2);
        jPCabecera2.setLayout(jPCabecera2Layout);
        jPCabecera2Layout.setHorizontalGroup(
            jPCabecera2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSeparador3)
            .addGroup(jPCabecera2Layout.createSequentialGroup()
                .addGroup(jPCabecera2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPCabecera2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(escudoAlmendralejo2)
                        .addGap(104, 104, 104)
                        .addComponent(iconoJugador2, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPCabecera2Layout.createSequentialGroup()
                        .addGap(76, 76, 76)
                        .addComponent(jLTituloCabecera2)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPCabecera2Layout.setVerticalGroup(
            jPCabecera2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPCabecera2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPCabecera2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(escudoAlmendralejo2)
                    .addComponent(iconoJugador2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jSeparador3, javax.swing.GroupLayout.PREFERRED_SIZE, 6, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLTituloCabecera2)
                .addContainerGap(7, Short.MAX_VALUE))
        );

        btnVolverReserva.setBackground(new java.awt.Color(183, 28, 28));
        btnVolverReserva.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        btnVolverReserva.setForeground(new java.awt.Color(255, 255, 255));
        btnVolverReserva.setText("Volver");
        btnVolverReserva.setToolTipText("Volver a la pantalla de inicio");
        btnVolverReserva.setBorderPainted(false);
        btnVolverReserva.setName("btVolverReserva"); // NOI18N
        btnVolverReserva.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVolverReservaActionPerformed(evt);
            }
        });

        jlIntrucciones.setForeground(new java.awt.Color(51, 51, 51));
        jlIntrucciones.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jlIntrucciones.setText(tInstrucciones);
        jlIntrucciones.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        btnFormulario.setBackground(new java.awt.Color(183, 28, 28));
        btnFormulario.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        btnFormulario.setForeground(new java.awt.Color(255, 255, 255));
        btnFormulario.setText("Reservar Pistas");
        btnFormulario.setToolTipText("Se abrirá el formulario para realizar la reserva de las pistas");
        btnFormulario.setBorderPainted(false);
        btnFormulario.setName("btnFormulario"); // NOI18N
        btnFormulario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFormularioActionPerformed(evt);
            }
        });

        jSeparador4.setBackground(new java.awt.Color(255, 255, 255));
        jSeparador4.setForeground(new java.awt.Color(183, 28, 28));

        jLImagen.setIcon(new javax.swing.ImageIcon(getClass().getResource("/di/imagenes/icono.png"))); // NOI18N

        javax.swing.GroupLayout jPPadelLayout = new javax.swing.GroupLayout(jPPadel);
        jPPadel.setLayout(jPPadelLayout);
        jPPadelLayout.setHorizontalGroup(
            jPPadelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPCabecera2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPPadelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jlIntrucciones, javax.swing.GroupLayout.PREFERRED_SIZE, 446, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLImagen)
                .addGap(43, 43, 43))
            .addComponent(jSeparador4)
            .addGroup(jPPadelLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPPadelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnFormulario, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnVolverReserva, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(33, 33, 33))
        );
        jPPadelLayout.setVerticalGroup(
            jPPadelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPPadelLayout.createSequentialGroup()
                .addComponent(jPCabecera2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPPadelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPPadelLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jlIntrucciones, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPPadelLayout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addComponent(jLImagen)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED, 28, Short.MAX_VALUE)
                .addComponent(jSeparador4, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnFormulario)
                .addGap(18, 18, 18)
                .addComponent(btnVolverReserva)
                .addContainerGap(22, Short.MAX_VALUE))
        );

        jPCondiciones.setBackground(new java.awt.Color(255, 255, 255));
        jPCondiciones.setName("jPCondiciones"); // NOI18N

        jPCabecera3.setBackground(new java.awt.Color(183, 28, 28));

        escudoAlmendralejo4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/di/imagenes/EscudoAlmendralejo.png"))); // NOI18N

        jLTituloCabecera4.setFont(new java.awt.Font("Roboto", 1, 20)); // NOI18N
        jLTituloCabecera4.setForeground(new java.awt.Color(255, 255, 255));
        jLTituloCabecera4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLTituloCabecera4.setText("¡BIENVENIDOS A LA APLICACIÓN DE RESERVA DE PISTAS DE PÁDEL!");

        iconoJugador4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/di/imagenes/logo_tenis.png"))); // NOI18N
        iconoJugador4.setText("jLabel1");

        jSeparador7.setBackground(new java.awt.Color(51, 51, 51));
        jSeparador7.setForeground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout jPCabecera3Layout = new javax.swing.GroupLayout(jPCabecera3);
        jPCabecera3.setLayout(jPCabecera3Layout);
        jPCabecera3Layout.setHorizontalGroup(
            jPCabecera3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSeparador7)
            .addGroup(jPCabecera3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPCabecera3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLTituloCabecera4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPCabecera3Layout.createSequentialGroup()
                        .addComponent(escudoAlmendralejo4)
                        .addGap(104, 104, 104)
                        .addComponent(iconoJugador4, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPCabecera3Layout.setVerticalGroup(
            jPCabecera3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPCabecera3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPCabecera3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(escudoAlmendralejo4)
                    .addComponent(iconoJugador4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jSeparador7, javax.swing.GroupLayout.PREFERRED_SIZE, 6, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLTituloCabecera4)
                .addContainerGap(7, Short.MAX_VALUE))
        );

        jScrollPanel.setBackground(new java.awt.Color(255, 255, 255));
        jScrollPanel.setBorder(null);
        jScrollPanel.setHorizontalScrollBar(null);

        jLabel3.setBackground(new java.awt.Color(255, 255, 255));
        jLabel3.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(51, 51, 51));
        jLabel3.setText(tCondiciones);
        jLabel3.setOpaque(true);
        jScrollPanel.setViewportView(jLabel3);

        jSeparador5.setForeground(new java.awt.Color(183, 28, 28));

        btnVolverCondiciones.setBackground(new java.awt.Color(183, 28, 28));
        btnVolverCondiciones.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        btnVolverCondiciones.setForeground(new java.awt.Color(255, 255, 255));
        btnVolverCondiciones.setText("Volver");
        btnVolverCondiciones.setToolTipText("Volver a la pantalla de inicio");
        btnVolverCondiciones.setBorderPainted(false);
        btnVolverCondiciones.setName("btnVolverCondiciones"); // NOI18N
        btnVolverCondiciones.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVolverCondicionesActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPCondicionesLayout = new javax.swing.GroupLayout(jPCondiciones);
        jPCondiciones.setLayout(jPCondicionesLayout);
        jPCondicionesLayout.setHorizontalGroup(
            jPCondicionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSeparador5)
            .addComponent(jPCabecera3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPCondicionesLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPCondicionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPCondicionesLayout.createSequentialGroup()
                        .addComponent(btnVolverCondiciones, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(35, 35, 35))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPCondicionesLayout.createSequentialGroup()
                        .addComponent(jScrollPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 619, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
        );
        jPCondicionesLayout.setVerticalGroup(
            jPCondicionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPCondicionesLayout.createSequentialGroup()
                .addComponent(jPCabecera3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 296, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jSeparador5, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnVolverCondiciones)
                .addContainerGap(55, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jpPrincipalLayout = new javax.swing.GroupLayout(jpPrincipal);
        jpPrincipal.setLayout(jpPrincipalLayout);
        jpPrincipalLayout.setHorizontalGroup(
            jpPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPPadel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPInicio, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPCondiciones, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jpPrincipalLayout.setVerticalGroup(
            jpPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPCondiciones, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jpPrincipalLayout.createSequentialGroup()
                .addGroup(jpPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jPInicio, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPPadel, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jMenuBarra.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                jMenuBarraMouseDragged(evt);
            }
        });
        jMenuBarra.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                jMenuBarraMousePressed(evt);
            }
        });

        jMenu1.setText("Menú");

        jmiInicio.setText("Inicio");
        jmiInicio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jmiInicioActionPerformed(evt);
            }
        });
        jMenu1.add(jmiInicio);

        jmiReservas.setText("Reservas");
        jmiReservas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jmiReservasActionPerformed(evt);
            }
        });
        jMenu1.add(jmiReservas);

        jmiCondiciones.setText("Condiciones");
        jmiCondiciones.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jmiCondicionesActionPerformed(evt);
            }
        });
        jMenu1.add(jmiCondiciones);

        jmiAyuda.setText("Ayuda");
        jMenu1.add(jmiAyuda);

        jmiSalir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/di/imagenes/x-clara.png"))); // NOI18N
        jmiSalir.setText("Salir");
        jmiSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jmiSalirActionPerformed(evt);
            }
        });
        jMenu1.add(jmiSalir);

        jMenuBarra.add(jMenu1);

        setJMenuBar(jMenuBarra);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jpPrincipal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jpPrincipal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

        
     public Component findByName(Container contenedor, String name) {
        for (Component comp : contenedor.getComponents()){
            if(name.equals(comp.getName())){
                return comp;
            } else if(comp instanceof Container){
                Component result = findByName((Container) comp, name);
                if(result != null){
                    return result;
                }
            }
        }
        return null;
    }
    
      
    /**
     * Función para desplazar la pantalla de posición y así colocarlo en cualquier lugar de la pantalla.
     * @param evt 
     */
    //se almacena la posición del puntero a la hora de presionar el botón derecho del ratón.
    private void jMenuBarraMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jMenuBarraMousePressed
        //se almacena la posición actual del puntero del ratón
        xMouse = evt.getX();
        yMouse = evt.getY();
    }//GEN-LAST:event_jMenuBarraMousePressed
    
    //método para desplazar la aplicación según se va desplazando el cursor
    private void jMenuBarraMouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jMenuBarraMouseDragged
        // se desplaza la ventana para posicionarla en el lugar que indiquemos con el puntero de ratón.
        // se obtiene el valor actual de la posición del puntero del Ratón.
        int x = evt.getXOnScreen();
        int y = evt.getYOnScreen();
        
        //se asigna la nueva posición del puntero en la pantalla
        this.setLocation(x-xMouse, y-yMouse);
    }//GEN-LAST:event_jMenuBarraMouseDragged

    /**
     * Eventos para interactuar con los botones de la aplicación
     * @param evt 
     */
    private void btnVolverCondicionesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverCondicionesActionPerformed
        //se vuelve a la pantalla principal de la aplicación
        cardLayout.show(jpPrincipal, "vistaInicio");
    }//GEN-LAST:event_btnVolverCondicionesActionPerformed

    private void btnReservarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReservarActionPerformed
        //se muestra la pantalla con las instrucciones y el acceso al formulario
        cardLayout.show(jpPrincipal, "vistaPadel");
    }//GEN-LAST:event_btnReservarActionPerformed

    private void btnCondicionesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCondicionesActionPerformed
        // se abre la pantalla de Condiciones de uso
        cardLayout.show(jpPrincipal, "vistaCondiciones");
    }//GEN-LAST:event_btnCondicionesActionPerformed

    private void btnCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarActionPerformed
        //se llama a la función para cerrar la aplicación
        cerrarAplicacion();
    }//GEN-LAST:event_btnCerrarActionPerformed

    /**
     * Metódos para interactuar con los botones, tanto de menú como de las pantallas.
     * @param evt 
     */
    private void btnFormularioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFormularioActionPerformed
        //se abre el jdialog, para rellenar el formalario de reserva
        //se cierra la pantalla principal
        this.setVisible(false);
        //se declara el jdialog, que hemos creado (indicanco cual es el padre, y si es modal)
        ReservaPistas rP = new ReservaPistas(this, true);
        rP.setVisible(true);
    }//GEN-LAST:event_btnFormularioActionPerformed

    private void btnVolverReservaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverReservaActionPerformed
        //se vuelve a la pantalla principal de la aplicación
        cardLayout.show(jpPrincipal, "vistaInicio");
    }//GEN-LAST:event_btnVolverReservaActionPerformed

    private void jmiInicioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jmiInicioActionPerformed
        //se vuelve a la pantalla principal de la aplicación
        cardLayout.show(jpPrincipal, "vistaInicio");
    }//GEN-LAST:event_jmiInicioActionPerformed

    private void jmiSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jmiSalirActionPerformed
        //se llama a la función para cerrar la aplicación
        cerrarAplicacion();
    }//GEN-LAST:event_jmiSalirActionPerformed

    private void jmiReservasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jmiReservasActionPerformed
        //se vuelve a la pantalla para abrir la vista de reservas
        cardLayout.show(jpPrincipal, "vistaPadel");
    }//GEN-LAST:event_jmiReservasActionPerformed

    private void jmiCondicionesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jmiCondicionesActionPerformed
        // TODO add your handling code here:// se abre la pantalla de Condiciones de uso
        cardLayout.show(jpPrincipal, "vistaCondiciones");
    }//GEN-LAST:event_jmiCondicionesActionPerformed
    
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(AppPistas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AppPistas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AppPistas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AppPistas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                Locale.setDefault(new Locale("es", "ES"));
                new AppPistas().setVisible(true);
            }
        });
        
    }
    

  
    /**************************************************************************
     * Getters para las pruebas de JUnit
     *************************************************************************/

    public CardLayout getCardLayout() {
        return cardLayout;
    }

    public JButton getBtnCondiciones() {
        return btnCondiciones;
    }

    public JButton getBtnFormulario() {
        return btnFormulario;
    }

    public JButton getBtnReservar() {
        return btnReservar;
    }

    public JButton getBtnVolverCondiciones() {
        return btnVolverCondiciones;
    }

    public JButton getBtnVolverReserva() {
        return btnVolverReserva;
    }

    public JPanel getjPCondiciones() {
        return jPCondiciones;
    }

    public JPanel getjPInicio() {
        return jPInicio;
    }

    public JPanel getjPPadel() {
        return jPPadel;
    }

    public JMenuItem getJmiCondiciones() {
        return jmiCondiciones;
    }

    public JMenuItem getJmiInicio() {
        return jmiInicio;
    }

    public JMenuItem getJmiReservas() {
        return jmiReservas;
    }


    public JPanel getJpPrincipal() {
        return jpPrincipal;
    }
    
    // Métodos para testing
    public void setHelp(Help help) {
        this.help = help;
    }
    
    public JMenuItem getJmiAyuda() {
        return jmiAyuda;
    }

    public JButton getBtnCerrar() {
        return btnCerrar;
    }

    public JMenuItem getJmiSalir() {
        return jmiSalir;
    }
          
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCerrar;
    private javax.swing.JButton btnCondiciones;
    private javax.swing.JButton btnFormulario;
    private javax.swing.JButton btnReservar;
    private javax.swing.JButton btnVolverCondiciones;
    private javax.swing.JButton btnVolverReserva;
    private imgenbackgroundbean.ComImagesBackground comImagesBackground1;
    private javax.swing.JLabel escudoAlmendralejo2;
    private javax.swing.JLabel escudoAlmendralejo3;
    private javax.swing.JLabel escudoAlmendralejo4;
    private javax.swing.JLabel iconoJugador2;
    private javax.swing.JLabel iconoJugador3;
    private javax.swing.JLabel iconoJugador4;
    private javax.swing.JLabel jLImagen;
    private javax.swing.JLabel jLTBienvenida;
    private javax.swing.JLabel jLTituloCabecera2;
    private javax.swing.JLabel jLTituloCabecera3;
    private javax.swing.JLabel jLTituloCabecera4;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenuBar jMenuBarra;
    private javax.swing.JPanel jPCabecera1;
    private javax.swing.JPanel jPCabecera2;
    private javax.swing.JPanel jPCabecera3;
    private javax.swing.JPanel jPCondiciones;
    private javax.swing.JPanel jPInicio;
    private javax.swing.JPanel jPPadel;
    private javax.swing.JScrollPane jScrollPanel;
    private javax.swing.JSeparator jSeparador3;
    private javax.swing.JSeparator jSeparador4;
    private javax.swing.JSeparator jSeparador5;
    private javax.swing.JSeparator jSeparador6;
    private javax.swing.JSeparator jSeparador7;
    private javax.swing.JLabel jlIntrucciones;
    private javax.swing.JMenuItem jmiAyuda;
    private javax.swing.JMenuItem jmiCondiciones;
    private javax.swing.JMenuItem jmiInicio;
    private javax.swing.JMenuItem jmiReservas;
    private javax.swing.JMenuItem jmiSalir;
    private javax.swing.JPanel jpPrincipal;
    // End of variables declaration//GEN-END:variables
}
