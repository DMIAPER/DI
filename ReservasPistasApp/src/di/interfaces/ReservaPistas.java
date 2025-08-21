/**
 * Clase ReservaPistas
 * Esta clase hereda de un JDialog, y representa el formulario que el usuario realize la reserva de la pistas.
 *
 * @author DMIAPER (Diógenes Miaja Pérez)
 * @version 1.5.0
 * fecha 17/05/20205
 */
package di.interfaces;
import java.awt.Color;
import java.awt.Container;
import java.awt.event.KeyEvent;
import javax.swing.*;
import java.util.Date;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import org.netbeans.validation.api.builtin.stringvalidation.StringValidators;
import org.netbeans.validation.api.ui.ValidationGroup;
import org.netbeans.validation.api.ui.swing.ValidationPanel;

public class ReservaPistas extends javax.swing.JDialog {

    //variables para almacenar la posición del puntero
    private int xMouse, yMouse;
    //variables de almacenamiento del formulario
    private String nombre, apellidos, telefono, horario,tipoReserva, nivel, fechaFormateada;
    private int numPlazas;
    private Date fecha;
    private GestionBBDD gestion;
    

    //obtenemos la fecha actual, simple
    LocalDate dateNow = LocalDate.now();
    //convertimos la fecha actual, para agregarla al tipo de dato del spinner
    Date fechaActual = Date.from(dateNow.atStartOfDay(ZoneId.systemDefault()).toInstant());

    
    //función para mostrar el prefijo internacional
    private void prefijoInternacional(String pais){
        /*
         Se utiliza un switch para rellenar el campo jlPinternacional que muestra el número
          de prefijo internacional con el símbolo + seguido de un número.
         */
        switch (pais) {
            case "ES":
            jlPInternacional.setText("+34");
            break;
        case "FR":
            jlPInternacional.setText("+33");
            break;
        case "PT":
            jlPInternacional.setText("+351");
            break;
        case "IT":
            jlPInternacional.setText("+39");
            break;
        case "DE":
            jlPInternacional.setText("+49");
            break;
        default:
            jlPInternacional.setText("");
            break;
        }
    }
    
    /**
     * Se activan los campos en caso de que sean partidos amistosos.
     */
    private void activarCampos(){
        jlTitulo2.setEnabled(true);
        jlTitulo3.setEnabled(true);
        jlTitulo4.setEnabled(true);
        jsNivelPartido.setEnabled(true);
        jlIniciacion.setEnabled(true);
        jlMedio.setEnabled(true);
        jlMedioAlto.setEnabled(true);
        jlAlto.setEnabled(true);
        jrPartidoAbierto.setEnabled(true);   
    }
    
    /**
     * Se activa el jslider para seleccionar el número de jugadores que se pueden apuntar por la web.
     */
    private void activarNumJugadores(){
        //Si el radioButton está activado se habilatará el slider
        //de lo contrario se desactiva
        jsNumJugadores.setEnabled(jrPartidoAbierto.isSelected());
    }
    
    /**
     * Se desactivan todos los campos en caso de que se vuelva a cambiar de tipo de reserva a Clase o Liga.
     */
    private void desactivarCampos(){
        jlTitulo2.setEnabled(false);
        jlTitulo3.setEnabled(false);
        jlTitulo4.setEnabled(false);
        jsNivelPartido.setEnabled(false);
        jlIniciacion.setEnabled(false);
        jlMedio.setEnabled(false);
        jlMedioAlto.setEnabled(false);
        jlAlto.setEnabled(false);
        jrPartidoAbierto.setEnabled(false);   
        jsNumJugadores.setEnabled(false);
    }
       
    /**
     * Fucion que almacena el los datos rellenos en el formulario
     */
    private void almacenarReserva(){
        nombre = jtNombre.getText();
        apellidos = jtApellidos.getText();
        telefono = jlPInternacional.getText()+jtTelefono.getText();
        fecha = (Date) jsFecha.getValue();
        //cambiamos el formato de la fecha para poder ver la fecha simple
        LocalDate fechaSimple = fecha.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        //configuramos el formato que queremos mostrar para la hora
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        fechaFormateada = fechaSimple.format(formato);
        horario = jsHoras.getValue().toString();
        //se almacena los datos para partidos amistosos
        
        //variable para obtener el valor de nivel del partido
        int nivelPartido;
        if(tipoReserva.equals("Amistoso")){
            nivelPartido = jsNivelPartido.getValue();
            numPlazas = jsNumJugadores.getValue();
            asignarNivel(nivelPartido);
        //en caso de que no sea un partido amistoso se almacenan las dos con 0
        }else{
            nivel = null;
            numPlazas =0;        
        }
    }
    
    //convertimos el valor seleccionado de nivel en texto
    private void asignarNivel(int nivelPartido){
        //estructura de control para convertir el nivel númerico en texto
        switch (nivelPartido) {
            case 0 -> nivel = "Iniciación";
            case 1 -> nivel = "Medio";
            case 2 -> nivel = "Medi-Alto";
            case 3 -> nivel = "Alto";
            default -> {}
        }
    }
    //se muestran los datos antes de finalizar la reserva
    private void mostrarDatos(){
        Object[] opciones = {"Cancelar", "Correcto"};
        String mensaje;
   
        //se utiliza if para mostrar diferentes mensajes segú el tipo de partido y el número de plazas disponibles
        if(tipoReserva.equals("Amistoso")){
            if(jrPartidoAbierto.isSelected()){
                mensaje = "<html>Estos son los datos introducidos:"+
                "<br>Su nombre y apellidos son: "+nombre+" "+apellidos+
                "<br>Su número de teléfono con prefijo internaciona es: "+telefono+
                "<br>la fecha selecciona para la reserva es: "+fechaFormateada+" y el horario indicado es: "+horario+
                "<br>El tipo de partido que se va a jugar es: "+tipoReserva+
                "<br>El nivel del partido que se va a jugar es: "+nivel+
                "<br>Ha indicado que el número de plazas abierta es: "+numPlazas+
                "<html>";
            }else{
                mensaje = "<html>Estos son los datos introducidos:"+
                "<br>Su nombre y apellidos son: "+nombre+" "+apellidos+
                "<br>Su número de teléfono con prefijo internaciona es: "+telefono+
                "<br>la fecha selecciona para la reserva es: "+fechaFormateada+" y el horario indicado es: "+horario+
                "<br>El tipo de partido que se va a jugar es: "+tipoReserva+
                "<br>El nivel del partido que se va a jugar es: "+nivel+
                "<br>El partido es cerrado."+
                "<html>";
            }
        }else{
            mensaje = "<html>Estos son los datos introducidos:"+
                "<br>Su nombre y apellidos son: "+nombre+" "+apellidos+
                "<br>Su número de teléfono con prefijo internaciona es: "+telefono+
                "<br>la fecha selecciona para la reserva es: "+fechaFormateada+" y el horario indicado es: "+horario+
                "<br>El tipo de partido que se va a jugar es: "+tipoReserva+
                "<html>";
        }
        
        //solicitamos mediante un joptionpane que el usuario verifique la informacion del formulario
        int seleccion = JOptionPane.showOptionDialog(jpPrincipal,
                mensaje,
                "Verifique si los datos son correctos",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                opciones,
                opciones[0]            
                );   
   
        //si el ussuario selecciona la opcio correcto
        if(seleccion == 1){
            if (gestion != null) {
                gestion.guardarReserva(nombre, apellidos, telefono, fecha, horario, tipoReserva, nivel, jrPartidoAbierto.isSelected(), numPlazas);
            } else {
                System.err.println("Error: 'gestion' es nulo");
            } 
            //mesaje de información 
            String informacion = "<html>La reserva se ha realizado correctamente"+
                    "<br>Se va a proceder a volver a la ventana inical de la aplicación."+
                    "<br>Gracias por usar este servicio.<html>";
            //se muestra el mensaje en joptionpane
            JOptionPane.showMessageDialog(jpPrincipal, 
                    informacion, 
                    "Reserva de Pistas de Pádel",
                    JOptionPane.INFORMATION_MESSAGE);
            //se limpia el formulario
            limpiarCampos();
            //finalizamos el cuadro de diálogo y volvemos al inico de la aplicación
            //cerramos el formulario
            this.setVisible(false);
            //se declara una nueva pantalla de inicio
            AppPistas pistas = new AppPistas();
            //Se muestra la pantalla de inicio.
            pistas.setVisible(true);
        }
        
        //en caso de que el usuario no comfirme los datos volverá al formulario  parar corregirlo
    }
    
    //funcion para limpiar los campos del formulario
    private void limpiarCampos(){
        //se le devuelve el placeholder y su color inicial
        jtApellidos.setText("Introduzca su nombre");
        jtApellidos.setForeground(new Color(204,204,204));
        //se le devuelve el placeholder y el color
        jtApellidos.setText("Introduzca sus apellidos");
        jtApellidos.setForeground(new Color(204,204,204));
        //se coloca el combobox en el primer item
        cbPInternacional.setSelectedIndex(0);
        //se le devuelve el placeholder y el color
        jtTelefono.setText("Introduzca su teléfono");
        jtTelefono.setForeground(new Color(204,204,204));
        jsFecha.setModel(new javax.swing.SpinnerDateModel(fechaActual, null, null, Calendar.DAY_OF_MONTH));
        //se reinicia el modelo del spinner
        SpinnerListModel modHoras = (SpinnerListModel) jsHoras.getModel();
        //se reinicia el modelo del spinner
        jsHoras.setValue(modHoras.getList().getFirst());
        //marcamos la primera opción del grupo de radiobuttons de la clase de partido
        jrbClase.setSelected(true);
        //reiniciamos el nivel
        jsNivelPartido.setValue(0);
        //se desmarca el radiobutton
        jrPartidoAbierto.setSelected(false);
        //se reinician las plazas de jugadores
        jsNumJugadores.setValue(1);
        //desactivamos los campos que no corresponde con la clase de partido seleccionado inicalmente
        desactivarCampos();
    }

    /**
     * @param parent
     * Creates new form NewJDialog
     * @param modal se recibe el valor para modal.
     */
    public ReservaPistas(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        //se indica en la posición que se pinta la pantalla
        this.setLocation(250, 25);
        
        //se obtiene el grupo de validaciones
        ValidationGroup group = validationPanel.getValidationGroup();
        //validaciones para el campo nombre
        group.add(jtNombre, StringValidators.REQUIRE_NON_EMPTY_STRING);
        //validacion para el campo apellidos
        group.add(jtApellidos, StringValidators.REQUIRE_NON_EMPTY_STRING);
        //validación para el campo teléfono
        group.add(jtTelefono, StringValidators.REQUIRE_VALID_INTEGER);
        
        //método para estar a la escucha de los cambios de eventos en la validación
        validationPanel.addChangeListener(e -> {
            // Obtenemos una variable booleana para almacenar el valor de la consulta
            boolean isValid = validationPanel.getProblem()== null;

            //si el valor obtenido es igaul a null
            //se devuelve activa el botón para realizar la reserva
            //si hay algún error se mantiene desactivado el botón reserva.
            jbReservar.setEnabled(isValid);
        });
      
        // Se instancia la ventana de ayuda que se debe de mostrar cuando se pulse la tecla "F1".
        String ventanaAyuda = "ventana_secundaria";
        // Se instancia la clase Help que se ha desarrollado
        Help help = new Help();
        // Se llama al método que permite mostrar la ayuda a través de la tecla F1 para el JDialog.
        help.ayudaJDialog(this, ventanaAyuda);
        
        // Métodos necesarios para realizar la prueba
        jbReservar.addActionListener(this::jbReservarActionPerformed);
        
        jtNombre.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(KeyEvent evt) {
                jtNombreKeyTyped(evt);
            }
        });
    }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        grupoTipoReserva = new javax.swing.ButtonGroup();
        jpPrincipal = new javax.swing.JPanel();
        jPCabecera2 = new javax.swing.JPanel();
        escudoAlmendralejo2 = new javax.swing.JLabel();
        jLTituloCabecera2 = new javax.swing.JLabel();
        iconoJugador2 = new javax.swing.JLabel();
        jSeparador3 = new javax.swing.JSeparator();
        jbVolverInicio = new javax.swing.JButton();
        jbReservar = new javax.swing.JButton();
        jLNombre = new javax.swing.JLabel();
        jLApellidos = new javax.swing.JLabel();
        jtNombre = new javax.swing.JTextField();
        jtApellidos = new javax.swing.JTextField();
        jLTelefono = new javax.swing.JLabel();
        cbPInternacional = new javax.swing.JComboBox<>();
        jlPInternacional = new javax.swing.JLabel();
        jtTelefono = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLTitulo1 = new javax.swing.JLabel();
        jLApellidos1 = new javax.swing.JLabel();
        jLFecha = new javax.swing.JLabel();
        jsFecha = new javax.swing.JSpinner();
        jsHoras = new javax.swing.JSpinner();
        jLHora = new javax.swing.JLabel();
        jLTipo = new javax.swing.JLabel();
        jrbClase = new javax.swing.JRadioButton();
        jrbLiga = new javax.swing.JRadioButton();
        jrbAmistoso = new javax.swing.JRadioButton();
        jLTitulo2 = new javax.swing.JLabel();
        jlTitulo2 = new javax.swing.JLabel();
        jlTitulo3 = new javax.swing.JLabel();
        jsNivelPartido = new javax.swing.JSlider();
        jlIniciacion = new javax.swing.JLabel();
        jlMedio = new javax.swing.JLabel();
        jlMedioAlto = new javax.swing.JLabel();
        jlAlto = new javax.swing.JLabel();
        jrPartidoAbierto = new javax.swing.JRadioButton();
        jlTitulo4 = new javax.swing.JLabel();
        jsNumJugadores = new javax.swing.JSlider();
        comImagesBackground1 = new imgenbackgroundbean.ComImagesBackground();
        validationPanel = new org.netbeans.validation.api.ui.swing.ValidationPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);

        jpPrincipal.setBackground(new java.awt.Color(255, 255, 255));

        jPCabecera2.setBackground(new java.awt.Color(183, 28, 28));
        jPCabecera2.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                jPCabecera2MouseDragged(evt);
            }
        });
        jPCabecera2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                jPCabecera2MousePressed(evt);
            }
        });

        escudoAlmendralejo2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/di/imagenes/EscudoAlmendralejo.png"))); // NOI18N

        jLTituloCabecera2.setFont(new java.awt.Font("Roboto", 1, 20)); // NOI18N
        jLTituloCabecera2.setForeground(new java.awt.Color(255, 255, 255));
        jLTituloCabecera2.setText("FORMUALARIO DE RESERVA");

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
                .addContainerGap()
                .addComponent(escudoAlmendralejo2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(iconoJugador2, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(50, 50, 50))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPCabecera2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLTituloCabecera2)
                .addGap(141, 141, 141))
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

        jbVolverInicio.setBackground(new java.awt.Color(183, 28, 28));
        jbVolverInicio.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jbVolverInicio.setForeground(new java.awt.Color(255, 255, 255));
        jbVolverInicio.setText("Volver");
        jbVolverInicio.setToolTipText("Se vuelve al incio de la aplicación");
        jbVolverInicio.setBorderPainted(false);
        jbVolverInicio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbVolverInicioActionPerformed(evt);
            }
        });

        jbReservar.setBackground(new java.awt.Color(183, 28, 28));
        jbReservar.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jbReservar.setForeground(new java.awt.Color(255, 255, 255));
        jbReservar.setText("Reservar");
        jbReservar.setToolTipText("Se confirmará la reserva con los datos introducidos");
        jbReservar.setBorderPainted(false);
        jbReservar.setEnabled(false);
        jbReservar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbReservarActionPerformed(evt);
            }
        });

        jLNombre.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jLNombre.setForeground(new java.awt.Color(51, 51, 51));
        jLNombre.setText("Nombre:");

        jLApellidos.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jLApellidos.setForeground(new java.awt.Color(51, 51, 51));
        jLApellidos.setText("Apellidos:");

        jtNombre.setBackground(new java.awt.Color(255, 255, 255));
        jtNombre.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jtNombre.setForeground(new java.awt.Color(51, 51, 51));
        jtNombre.setToolTipText("Introduzca su nombre");
        jtNombre.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, java.awt.Color.darkGray, java.awt.Color.white, java.awt.Color.lightGray, java.awt.Color.white));
        jtNombre.setName("Nombre"); // NOI18N
        jtNombre.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                jtNombreFocusLost(evt);
            }
        });
        jtNombre.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                jtNombreMousePressed(evt);
            }
        });
        jtNombre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtNombreActionPerformed(evt);
            }
        });
        jtNombre.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jtNombreKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jtNombreKeyTyped(evt);
            }
        });

        jtApellidos.setBackground(new java.awt.Color(255, 255, 255));
        jtApellidos.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jtApellidos.setForeground(new java.awt.Color(51, 51, 51));
        jtApellidos.setToolTipText("Introduzca su nombre");
        jtApellidos.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, java.awt.Color.darkGray, java.awt.Color.white, java.awt.Color.lightGray, java.awt.Color.white));
        jtApellidos.setName("Apellidos"); // NOI18N
        jtApellidos.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                jtApellidosFocusLost(evt);
            }
        });
        jtApellidos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                jtApellidosMousePressed(evt);
            }
        });
        jtApellidos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtApellidosActionPerformed(evt);
            }
        });
        jtApellidos.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jtApellidosKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jtApellidosKeyTyped(evt);
            }
        });

        jLTelefono.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jLTelefono.setForeground(new java.awt.Color(51, 51, 51));
        jLTelefono.setText("Teléfono:");

        cbPInternacional.setBackground(new java.awt.Color(255, 255, 255));
        cbPInternacional.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        cbPInternacional.setForeground(new java.awt.Color(51, 51, 51));
        cbPInternacional.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "País", "ES", "PT", "FR", "IT", "DE" }));
        cbPInternacional.setToolTipText("Seleccion el país para que se muestre el prefijo internacional.");
        cbPInternacional.setName("País"); // NOI18N
        cbPInternacional.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbPInternacionalActionPerformed(evt);
            }
        });

        jlPInternacional.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jlPInternacional.setForeground(new java.awt.Color(51, 51, 51));
        jlPInternacional.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jlPInternacional.setText("+00");
        jlPInternacional.setToolTipText("Prefijo telefónico");
        jlPInternacional.setAlignmentY(0.0F);

        jtTelefono.setBackground(new java.awt.Color(255, 255, 255));
        jtTelefono.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jtTelefono.setForeground(new java.awt.Color(51, 51, 51));
        jtTelefono.setToolTipText("Ingrese su número de teléfono");
        jtTelefono.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, java.awt.Color.darkGray, java.awt.Color.white, java.awt.Color.lightGray, java.awt.Color.white));
        jtTelefono.setName("Teléfono"); // NOI18N
        jtTelefono.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                jtTelefonoFocusLost(evt);
            }
        });
        jtTelefono.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                jtTelefonoMousePressed(evt);
            }
        });
        jtTelefono.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtTelefonoActionPerformed(evt);
            }
        });
        jtTelefono.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jtTelefonoKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jtTelefonoKeyTyped(evt);
            }
        });

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/di/imagenes/perfil.png"))); // NOI18N

        jLTitulo1.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLTitulo1.setForeground(new java.awt.Color(183, 28, 28));
        jLTitulo1.setText("Datos Personales");

        jLApellidos1.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jLApellidos1.setForeground(new java.awt.Color(51, 51, 51));
        jLApellidos1.setText("Seleccione su país:");

        jLFecha.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jLFecha.setForeground(new java.awt.Color(51, 51, 51));
        jLFecha.setText("Fecha de Reserva");

        //Se crea el objeto y se le asigna la fecha obtenida, y se indica que cambia la fecha por días del mes.
        jsFecha.setModel(new javax.swing.SpinnerDateModel(fechaActual, null, null, Calendar.DAY_OF_MONTH));
        jsFecha.setToolTipText("Seleccione el día que quieres reservar la pista");
        jsFecha.setBorder(null);
        jsFecha.setName("Fecha Reserva"); // NOI18N

        jsHoras.setModel(new javax.swing.SpinnerListModel(new String[] {"17:00 h", "18:30 h", "20:00 h", "21:30 h"}));
        jsHoras.setBorder(null);
        jsHoras.setName("Hora Reserva"); // NOI18N

        jLHora.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jLHora.setForeground(new java.awt.Color(51, 51, 51));
        jLHora.setText("Hora de la Reserva");

        jLTipo.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jLTipo.setForeground(new java.awt.Color(51, 51, 51));
        jLTipo.setText("Tipo de Reserva");

        jrbClase.setBackground(new java.awt.Color(255, 255, 255));
        grupoTipoReserva.add(jrbClase);
        jrbClase.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jrbClase.setForeground(new java.awt.Color(51, 51, 51));
        jrbClase.setSelected(true);
        jrbClase.setText("Clase");
        jrbClase.setToolTipText("Tipo de partidos de entrenamiento con competición");
        jrbClase.setBorderPainted(true);
        jrbClase.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jrbClaseActionPerformed(evt);
            }
        });

        jrbLiga.setBackground(new java.awt.Color(255, 255, 255));
        grupoTipoReserva.add(jrbLiga);
        jrbLiga.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jrbLiga.setForeground(new java.awt.Color(51, 51, 51));
        jrbLiga.setText("Liga");
        jrbLiga.setToolTipText("Partido de competición o torne  regular");
        jrbLiga.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jrbLigaActionPerformed(evt);
            }
        });

        jrbAmistoso.setBackground(new java.awt.Color(255, 255, 255));
        grupoTipoReserva.add(jrbAmistoso);
        jrbAmistoso.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jrbAmistoso.setForeground(new java.awt.Color(51, 51, 51));
        jrbAmistoso.setText("Amistoso");
        jrbAmistoso.setToolTipText("Partido sin ningún valor en Ranking o de liga");
        jrbAmistoso.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jrbAmistosoActionPerformed(evt);
            }
        });

        jLTitulo2.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLTitulo2.setForeground(new java.awt.Color(183, 28, 28));
        jLTitulo2.setText("Datos de la Reserva");

        jlTitulo2.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jlTitulo2.setForeground(new java.awt.Color(51, 51, 51));
        jlTitulo2.setText("* En caso de partido amistoso deberá rellenar los siguientes campos.");
        jlTitulo2.setEnabled(false);

        jlTitulo3.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jlTitulo3.setForeground(new java.awt.Color(51, 51, 51));
        jlTitulo3.setText("Nivel de partido amistoso");
        jlTitulo3.setEnabled(false);

        jsNivelPartido.setMajorTickSpacing(1);
        jsNivelPartido.setMaximum(3);
        jsNivelPartido.setPaintTicks(true);
        jsNivelPartido.setToolTipText("");
        jsNivelPartido.setValue(0);
        jsNivelPartido.setEnabled(false);

        jlIniciacion.setFont(new java.awt.Font("Roboto", 1, 10)); // NOI18N
        jlIniciacion.setForeground(new java.awt.Color(51, 51, 51));
        jlIniciacion.setText("Iniciación");
        jlIniciacion.setEnabled(false);

        jlMedio.setFont(new java.awt.Font("Roboto", 1, 10)); // NOI18N
        jlMedio.setForeground(new java.awt.Color(51, 51, 51));
        jlMedio.setText("Medio");
        jlMedio.setEnabled(false);

        jlMedioAlto.setFont(new java.awt.Font("Roboto", 1, 10)); // NOI18N
        jlMedioAlto.setForeground(new java.awt.Color(51, 51, 51));
        jlMedioAlto.setText("Medio-Alto");
        jlMedioAlto.setEnabled(false);

        jlAlto.setFont(new java.awt.Font("Roboto", 1, 10)); // NOI18N
        jlAlto.setForeground(new java.awt.Color(51, 51, 51));
        jlAlto.setText("Alto");
        jlAlto.setEnabled(false);

        jrPartidoAbierto.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jrPartidoAbierto.setForeground(new java.awt.Color(51, 51, 51));
        jrPartidoAbierto.setText("Partido abierto");
        jrPartidoAbierto.setToolTipText("En caso de marca este casilla se podrá indicar cuantos plazas quedan disponibles para poder jugar");
        jrPartidoAbierto.setEnabled(false);
        jrPartidoAbierto.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jrPartidoAbierto.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);
        jrPartidoAbierto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jrPartidoAbiertoActionPerformed(evt);
            }
        });

        jlTitulo4.setFont(new java.awt.Font("Roboto", 1, 10)); // NOI18N
        jlTitulo4.setForeground(new java.awt.Color(51, 51, 51));
        jlTitulo4.setText("(Jugadores registrados se podrán incribir a este partido por la web)");
        jlTitulo4.setEnabled(false);

        jsNumJugadores.setFont(new java.awt.Font("Roboto", 1, 10)); // NOI18N
        jsNumJugadores.setForeground(new java.awt.Color(51, 51, 51));
        jsNumJugadores.setMajorTickSpacing(1);
        jsNumJugadores.setMaximum(3);
        jsNumJugadores.setMinimum(1);
        jsNumJugadores.setPaintLabels(true);
        jsNumJugadores.setPaintTicks(true);
        jsNumJugadores.setToolTipText("Seleccione el número de plazas disponibles para el partido");
        jsNumJugadores.setValue(0);
        jsNumJugadores.setEnabled(false);

        comImagesBackground1.setBackground(new java.awt.Color(255, 255, 255));
        comImagesBackground1.setImagesBackground(new imgenbackgroundbean.ImagesBackground(new java.io.File("C:\\Program Files\\NetBeans-24"), 1.0f,new java.io.File("C:\\Program Files\\NetBeans-24"), 1.0f));

        javax.swing.GroupLayout comImagesBackground1Layout = new javax.swing.GroupLayout(comImagesBackground1);
        comImagesBackground1.setLayout(comImagesBackground1Layout);
        comImagesBackground1Layout.setHorizontalGroup(
            comImagesBackground1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 314, Short.MAX_VALUE)
        );
        comImagesBackground1Layout.setVerticalGroup(
            comImagesBackground1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 51, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jpPrincipalLayout = new javax.swing.GroupLayout(jpPrincipal);
        jpPrincipal.setLayout(jpPrincipalLayout);
        jpPrincipalLayout.setHorizontalGroup(
            jpPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPCabecera2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jpPrincipalLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jpPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jpPrincipalLayout.createSequentialGroup()
                        .addGroup(jpPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jpPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(jLTitulo1, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLNombre, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLApellidos1)
                            .addGroup(jpPrincipalLayout.createSequentialGroup()
                                .addComponent(cbPInternacional, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jlPInternacional, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jpPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jpPrincipalLayout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 2, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jtApellidos, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jpPrincipalLayout.createSequentialGroup()
                                .addComponent(jLApellidos, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(validationPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(30, 30, 30))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jpPrincipalLayout.createSequentialGroup()
                        .addGroup(jpPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jlTitulo2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(jpPrincipalLayout.createSequentialGroup()
                                .addGroup(jpPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jlTitulo3)
                                    .addComponent(jLTitulo2, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jpPrincipalLayout.createSequentialGroup()
                                        .addGroup(jpPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jsFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(18, 18, 18)
                                        .addGroup(jpPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(jLHora, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(jsHoras, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(30, 30, 30)
                                        .addGroup(jpPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLTipo)
                                            .addGroup(jpPrincipalLayout.createSequentialGroup()
                                                .addComponent(jrbClase, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jrbLiga, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addGroup(jpPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addComponent(jrbAmistoso, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                                    .addGroup(jpPrincipalLayout.createSequentialGroup()
                                        .addComponent(jrPartidoAbierto, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(jpPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(jpPrincipalLayout.createSequentialGroup()
                                                .addComponent(jlIniciacion, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(26, 26, 26)
                                                .addComponent(jlMedio, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(28, 28, 28)
                                                .addComponent(jlMedioAlto, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(26, 26, 26)
                                                .addComponent(jlAlto, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(jpPrincipalLayout.createSequentialGroup()
                                                .addGap(16, 16, 16)
                                                .addComponent(jsNivelPartido, javax.swing.GroupLayout.PREFERRED_SIZE, 231, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addComponent(jlTitulo4, javax.swing.GroupLayout.PREFERRED_SIZE, 311, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addGap(19, 19, 19))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jpPrincipalLayout.createSequentialGroup()
                        .addComponent(jsNumJugadores, javax.swing.GroupLayout.PREFERRED_SIZE, 231, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(115, 115, 115))
                    .addGroup(jpPrincipalLayout.createSequentialGroup()
                        .addComponent(comImagesBackground1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(55, 55, 55)
                        .addGroup(jpPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jbVolverInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jbReservar, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        jpPrincipalLayout.setVerticalGroup(
            jpPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jpPrincipalLayout.createSequentialGroup()
                .addComponent(jPCabecera2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addGroup(jpPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jpPrincipalLayout.createSequentialGroup()
                        .addComponent(jLTitulo1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jpPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLNombre)
                            .addComponent(jLApellidos)))
                    .addComponent(validationPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jpPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jpPrincipalLayout.createSequentialGroup()
                        .addGroup(jpPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jtApellidos, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jpPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLApellidos1)
                            .addComponent(jLTelefono))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jpPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cbPInternacional, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jlPInternacional)
                            .addComponent(jtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLTitulo2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jpPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLFecha)
                    .addComponent(jLHora)
                    .addComponent(jLTipo))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jpPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jsFecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jsHoras, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jrbClase)
                    .addComponent(jrbLiga)
                    .addComponent(jrbAmistoso))
                .addGap(18, 18, 18)
                .addComponent(jlTitulo2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jlTitulo3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jsNivelPartido, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jpPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jlIniciacion)
                    .addComponent(jlMedio)
                    .addComponent(jlMedioAlto)
                    .addComponent(jlAlto))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jpPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jrPartidoAbierto)
                    .addComponent(jlTitulo4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jsNumJugadores, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jpPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jpPrincipalLayout.createSequentialGroup()
                        .addGap(9, 9, 9)
                        .addComponent(jbVolverInicio)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jbReservar))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jpPrincipalLayout.createSequentialGroup()
                        .addGap(8, 8, 8)
                        .addComponent(comImagesBackground1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(18, Short.MAX_VALUE))
        );

        //configuramos el formato de fecha que se mostrará para ver la fecha en el spinner sín las horas.
        JSpinner.DateEditor editor = new JSpinner.DateEditor(jsFecha, "dd/MM/yyyy");
        //se le asigna el formato que se mostrará en el spinner.
        jsFecha.setEditor(editor);
        //asiganamos a la variable tipoReserva un valor
        tipoReserva = jrbClase.getText();

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jpPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, 494, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jpPrincipal, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    //Se almacena el tipo de partido y desactivan los campos de paritvos amistosos en caso de que esten activos.
    private void jrbClaseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jrbClaseActionPerformed
        //Se almacena el tipo de partido en la variable reservada
        tipoReserva = jrbClase.getText();
        //se desactivan los campos de partidos amistosos en caso de que esten activos
        desactivarCampos();
    }//GEN-LAST:event_jrbClaseActionPerformed

    /**
     * Cuando se seleccione del combolist el país se mostrará el prefijo en el jlabel 
     * que corresponde al país seleccionado.
     * @param evt 
     */
    private void cbPInternacionalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbPInternacionalActionPerformed
        //se almacena el string del campo selecionado en el combolist
        String pais = cbPInternacional.getSelectedItem().toString();
        //se llama ala función pasando como argumento la variable obtenida
        prefijoInternacional(pais);
        cbPInternacional.setBackground(new Color(204,204,204));
    }//GEN-LAST:event_cbPInternacionalActionPerformed
       
    //Se almacena el tipo de partido y desactivan los campos de paritvos amistosos en caso de que esten activos.
    private void jrbLigaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jrbLigaActionPerformed
        //Se almacena el tipo de partido en la variable reservada
        tipoReserva = jrbLiga.getText();
        //se desactivan los campos de partidos amistosos en caso de que esten activos
        desactivarCampos();
    }//GEN-LAST:event_jrbLigaActionPerformed
    
//Se almacena el tipo de partido y se activan los campos de partidos amistosos en caso de que esten activos.
    private void jrbAmistosoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jrbAmistosoActionPerformed
        //Se almacena el tipo de partido en la variable reservada
        tipoReserva = jrbAmistoso.getText();
        //se activan los campos de partidos amistosos
        activarCampos();
    }//GEN-LAST:event_jrbAmistosoActionPerformed
    
    //Se activa el slider para inicar las plazas libres para apuntarse al partido
    private void jrPartidoAbiertoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jrPartidoAbiertoActionPerformed
        //se llama a la función para activa el slider para indicar el número de jugadores
        activarNumJugadores();
    }//GEN-LAST:event_jrPartidoAbiertoActionPerformed

    /**
     * Sejecuta el evento para realizar la reserva a la hora de enviar los datos introducidos
     * @param evt 
     */
    private void jbReservarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbReservarActionPerformed
                              
        // Validar nombre y apellidos
        if(jtNombre.getText().equals("Introduzca su nombre")){
            JOptionPane.showMessageDialog(jpPrincipal, 
                    "Introduzca su nombre",
                    "Error al rellenar el campo",
                    JOptionPane.ERROR_MESSAGE);
            jtNombre.setForeground(new Color(255, 0, 0));
        } else if(jtApellidos.getText().equals("Introduzca sus apellidos")){
            JOptionPane.showMessageDialog(jpPrincipal, 
                    "Introduzca sus apellidos",
                    "Error al rellenar el campo",
                    JOptionPane.ERROR_MESSAGE);
            jtApellidos.setForeground(new Color(255, 0, 0));
        } else if(cbPInternacional.getSelectedItem().toString().equals("País")){
            JOptionPane.showMessageDialog(jpPrincipal, 
                    "Seleccione un prefijo internacional",
                    "Error al rellenar el campo",
                    JOptionPane.ERROR_MESSAGE);
            cbPInternacional.setBackground(new Color(255,0,0));
        } else if(jtTelefono.getText().equals("Introduzca su teléfono")){
            JOptionPane.showMessageDialog(jpPrincipal, 
                    "Introducir un teléfono de contacto",
                    "Error al rellenar el campo",
                    JOptionPane.ERROR_MESSAGE);
            jtTelefono.setForeground(new Color(255,0,0));
        } else if(jtTelefono.getText().length() != 9){
            JOptionPane.showMessageDialog(jpPrincipal, 
                    "El número introducido no es válido",
                    "Error al rellenar el campo",
                    JOptionPane.ERROR_MESSAGE);
            jtTelefono.setForeground(new Color(255,0,0));
        } else {
            // Llamar a la lógica de almacenamiento de la reserva
            almacenarReserva();
            // Mostrar resultados/datos, si aplica
            mostrarDatos();
        }

    }//GEN-LAST:event_jbReservarActionPerformed

    /**
     * Se ejecuta el evento para volver a la pantalla de inicio sin realizar la reserva.
     * @param evt 
     */
    private void jbVolverInicioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbVolverInicioActionPerformed
        // método para salir de la aplicación
        //Opciones que se mostrarán en los botones del JOptionPane
        Object[] opciones = {"Cancelar", "Salir"};
        //Mensaje que se muestra como advertencia.
        String mensaje = "<html>¿Desea finalizar el proceso?"+
                "<br>Le recordamos que se perderá la información introducida</htm>";
        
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
        
        //si el usuario quiere finalizar el proceso de reserva se le enviará a la pantalla de incio.
        if(seleccion == 1){
            JOptionPane.showMessageDialog(jpPrincipal, 
                    "Se le enviará a la pantalla de inicio",
                    "Finalizando proceso de reserva",
                    JOptionPane.INFORMATION_MESSAGE);
            //finalizamos el cuadro de diálogo y volvemos al inico de la aplicación
            //cerramos el formulario
            this.setVisible(false);
            //se declara una nueva pantalla de inicio
            AppPistas pistas = new AppPistas();
            //Se muestra la pantalla de inicio.
            pistas.setVisible(true);
        }
    }//GEN-LAST:event_jbVolverInicioActionPerformed

    /**
     * Controlamos que el campo se restaure cuando no se introduzca información y se quede en blanco
     * @param evt 
     */
    private void jtNombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtNombreActionPerformed
        //se llama a la función para controlar los campos
        //controlarCampos(jtNombre);
    }//GEN-LAST:event_jtNombreActionPerformed

    private void jtNombreKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtNombreKeyPressed
        //se llama a la función para controlar los campos
        //controlarCampos(jtNombre);
    }//GEN-LAST:event_jtNombreKeyPressed

    private void jtNombreMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jtNombreMousePressed
        //se llama a la función para controlar los campos
        //controlarCampos(jtNombre);
    }//GEN-LAST:event_jtNombreMousePressed

    private void jtApellidosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtApellidosActionPerformed
        //se llama a la función para controlar los campos
        //controlarCampos(jtApellidos);
    }//GEN-LAST:event_jtApellidosActionPerformed

    private void jtApellidosKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtApellidosKeyPressed
        //se llama a la función para controlar los campos
        //controlarCampos(jtApellidos);
    }//GEN-LAST:event_jtApellidosKeyPressed

    private void jtApellidosMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jtApellidosMousePressed
        //se llama a la función para controlar los campos
        //controlarCampos(jtApellidos);
    }//GEN-LAST:event_jtApellidosMousePressed

    private void jtTelefonoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtTelefonoActionPerformed
        //se llama a la función para controlar los campos
        //controlarCampos(jtTelefono);
    }//GEN-LAST:event_jtTelefonoActionPerformed

    private void jtTelefonoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtTelefonoKeyPressed
        //se llama a la función para controlar los campos
        //controlarCampos(jtTelefono);
    }//GEN-LAST:event_jtTelefonoKeyPressed

    private void jtTelefonoMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jtTelefonoMousePressed
        //se llama a la función para controlar los campos
        //controlarCampos(jtTelefono);
    }//GEN-LAST:event_jtTelefonoMousePressed

    /**
     * Controlamos que si los campos pierden el foco ser restablezcan los campos
     * si están vacios.
     * @param evt 
     */
    private void jtNombreFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jtNombreFocusLost
        //se llama a la función restablecerCampos si pierde el foco y esta vacio
        //restablecerCampos(jtNombre);
    }//GEN-LAST:event_jtNombreFocusLost

    private void jtApellidosFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jtApellidosFocusLost
        //se llama a la función restablecerCampos si pierde el foco y esta vacio
        //restablecerCampos(jtApellidos);
    }//GEN-LAST:event_jtApellidosFocusLost

    private void jtTelefonoFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jtTelefonoFocusLost
        //se llama a la función restablecerCampos si pierde el foco y esta vacio
        //restablecerCampos(jtTelefono);
    }//GEN-LAST:event_jtTelefonoFocusLost

    /**
     * Controlamos los datos que se introducen en los campos para para que no
     * se introduzcan datos equivocados
     * @param evt 
     */
    
    private void jtNombreKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtNombreKeyTyped
        char c = evt.getKeyChar();
        String textoActual = jtNombre.getText();

        // Si hay más de 2 palabras, rechazar entrada
        String[] palabras = textoActual.split("\\s+");
        if (palabras.length >= 2 && c == ' ') {
            evt.consume(); // Consumimos el espacio adicional
            JOptionPane.showMessageDialog(this, "Solo puede introducir un nombre compuesto por máximo dos palabras.", "Error", JOptionPane.ERROR_MESSAGE);
        }

        // Validar solo letras y espacios
        if (!(Character.isLetter(c) || c == ' ')) {
            evt.consume();
        }
    }//GEN-LAST:event_jtNombreKeyTyped

    private void jtApellidosKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtApellidosKeyTyped
        //almacenamos el caracter presionado
        char tecla = evt.getKeyChar();
        //Se divide el contenido por espacio, de este modo se controla que haya más de un nombre compuesto por dos nombres
        String[] palabras = jtApellidos.getText().split("\\s+");
        //si se introduce un valor que no sea numerico no se introduce en el campo
        if (tecla == KeyEvent.VK_BACK_SPACE || tecla == KeyEvent.VK_DELETE) {
            // Salir del método sin consumir el evento
            return; 
        }else if (!Character.isLetter(tecla) && tecla != ' ') {
            //evento que evita que se introduzcan los datos introducidos por el teclado
            evt.consume();
            //evitamos introducir mas de dos nombres
        }else if(palabras.length >=2 && tecla == ' '){
            String mensaje = "<html>Por favor, ingrese sus apellidos sin incluir preposiciones o partículas <br>"+
                             "Si alguno de sus apellidos o los dos están compuestos por varios apellidos, por favor, introduzca solo el primero de cada uno de ellos.</html>"   ;
            JOptionPane.showMessageDialog(jpPrincipal, 
                    mensaje,
                    "Error al introducir apellido",
                    JOptionPane.ERROR_MESSAGE);
            //evento que evita que se siga introduciiendo datos
            evt.consume();
        }  
    }//GEN-LAST:event_jtApellidosKeyTyped

    private void jtTelefonoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtTelefonoKeyTyped
        //almacenamos el caracter presionado
        char tecla = evt.getKeyChar();
        //si se introduce un valor que no sea numerico no se introduce en el campo
        
        if (tecla == KeyEvent.VK_BACK_SPACE || tecla == KeyEvent.VK_DELETE) {
            // Salir del método sin consumir el evento
            return; 
        }else if (!Character.isDigit(tecla)){
            JOptionPane.showMessageDialog(jpPrincipal, 
                    "Solo se pueden introducir números",
                    "Error al introducir teléfono",
                    JOptionPane.ERROR_MESSAGE);
            //evento que no permite que se introduzca el valor obtenido por teclado
            evt.consume();
        }else if(jtTelefono.getText().length()>8){
            JOptionPane.showMessageDialog(jpPrincipal, 
                    "Solo se pueden introducir 9 números",
                    "Error al introducir teléfono",
                    JOptionPane.ERROR_MESSAGE);
            //evento que no permite que se introduzca el valor obtenido por teclado
            evt.consume();
        }
    }//GEN-LAST:event_jtTelefonoKeyTyped

    private void jPCabecera2MouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPCabecera2MouseDragged
        // se desplaza la ventana para posicionarla en el lugar que indiquemos con el puntero de ratón.
        // se obtiene el valor actual de la posición del puntero del Ratón.
        int x = evt.getXOnScreen();
        int y = evt.getYOnScreen();
        
        //se asigna la nueva posición del puntero en la pantalla
        this.setLocation(x-xMouse, y-yMouse);
    }//GEN-LAST:event_jPCabecera2MouseDragged

    private void jPCabecera2MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPCabecera2MousePressed
        //se almacena la posición actual del puntero del ratón
        xMouse = evt.getX();
        yMouse = evt.getY();
    }//GEN-LAST:event_jPCabecera2MousePressed
    
    
    /***************************************************************************
     * GETTER PARA LAS PRUEBAS
     **************************************************************************/

    public JButton getJbReservar() {
        return jbReservar;
    }

    public JButton getJbVolverInicio() {
        return jbVolverInicio;
    }

    public JSpinner getJsFecha() {
        return jsFecha;
    }

    public JSpinner getJsHoras() {
        return jsHoras;
    }

    public JTextField getJtApellidos() {
        return jtApellidos;
    }

    public JTextField getJtNombre() {
        return jtNombre;
    }

 
    public JTextField getJtTelefono() {
        return jtTelefono;
    }
    
    public Container getDialogContainer(){
        return this.getContentPane();
    }

    public JComboBox<String> getCbPInternacional() {
        return cbPInternacional;
    }

    public JRadioButton getJrPartidoAbierto() {
        return jrPartidoAbierto;
    }

    public JRadioButton getJrbAmistoso() {
        return jrbAmistoso;
    }

    public JRadioButton getJrbClase() {
        return jrbClase;
    }

    public JRadioButton getJrbLiga() {
        return jrbLiga;
    }

    public JSlider getJsNivelPartido() {
        return jsNivelPartido;
    }

    public JSlider getJsNumJugadores() {
        return jsNumJugadores;
    }

    public String getTipoReserva() {
        return tipoReserva;
    }
    
    // Método para inyectar el mock
    public void setGestion(GestionBBDD gestion) {
        this.gestion = gestion;
    }

    public JLabel getJlPInternacional() {
        return jlPInternacional;
    }
    
    public ValidationPanel getValidationPanel() {
        return validationPanel;
    }
    

    public void setTipoReserva(String tipoReserva) {
        this.tipoReserva = tipoReserva;
    }
    
    
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> cbPInternacional;
    private imgenbackgroundbean.ComImagesBackground comImagesBackground1;
    private javax.swing.JLabel escudoAlmendralejo2;
    private javax.swing.ButtonGroup grupoTipoReserva;
    private javax.swing.JLabel iconoJugador2;
    private javax.swing.JLabel jLApellidos;
    private javax.swing.JLabel jLApellidos1;
    private javax.swing.JLabel jLFecha;
    private javax.swing.JLabel jLHora;
    private javax.swing.JLabel jLNombre;
    private javax.swing.JLabel jLTelefono;
    private javax.swing.JLabel jLTipo;
    private javax.swing.JLabel jLTitulo1;
    private javax.swing.JLabel jLTitulo2;
    private javax.swing.JLabel jLTituloCabecera2;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPCabecera2;
    private javax.swing.JSeparator jSeparador3;
    private javax.swing.JButton jbReservar;
    private javax.swing.JButton jbVolverInicio;
    private javax.swing.JLabel jlAlto;
    private javax.swing.JLabel jlIniciacion;
    private javax.swing.JLabel jlMedio;
    private javax.swing.JLabel jlMedioAlto;
    private javax.swing.JLabel jlPInternacional;
    private javax.swing.JLabel jlTitulo2;
    private javax.swing.JLabel jlTitulo3;
    private javax.swing.JLabel jlTitulo4;
    private javax.swing.JPanel jpPrincipal;
    private javax.swing.JRadioButton jrPartidoAbierto;
    private javax.swing.JRadioButton jrbAmistoso;
    private javax.swing.JRadioButton jrbClase;
    private javax.swing.JRadioButton jrbLiga;
    private javax.swing.JSpinner jsFecha;
    private javax.swing.JSpinner jsHoras;
    private javax.swing.JSlider jsNivelPartido;
    private javax.swing.JSlider jsNumJugadores;
    private javax.swing.JTextField jtApellidos;
    private javax.swing.JTextField jtNombre;
    private javax.swing.JTextField jtTelefono;
    private org.netbeans.validation.api.ui.swing.ValidationPanel validationPanel;
    // End of variables declaration//GEN-END:variables
}
