package pkg;
import javax.swing.JFrame;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class VistaAhorcado extends JFrame{

	private Juego juego;
    private JLabel lblPalabra, lblMarcador, lblEstado, lblIntentos, lblLetras;
    private JTextField txtLetra;
    private JButton btnIntentar, btnSiguiente;
    private PanelAhorcado panelAhorcado;
    
    public VistaAhorcado() {
        setTitle("Ahorcado Simple");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
    }
    
    
    public void pedirNombres() {
        String nombre1 = JOptionPane.showInputDialog(this, "Nombre Jugador 1:");
        String nombre2 = JOptionPane.showInputDialog(this, "Nombre Jugador 2:");
        
        if (nombre1 == null || nombre1.trim().isEmpty()) nombre1 = "Jugador 1";
        if (nombre2 == null || nombre2.trim().isEmpty()) nombre2 = "Jugador 2";
        
        juego = new Juego(nombre1, nombre2);
    }
    
    public void configurarInterfaz() {
        setLayout(new BorderLayout());
        
        JPanel panelSuperior = new JPanel(new GridLayout(3, 1));
        
        lblMarcador = new JLabel("", SwingConstants.CENTER);
        lblEstado = new JLabel("", SwingConstants.CENTER);
        lblPalabra = new JLabel("", SwingConstants.CENTER);
        lblPalabra.setFont(new Font("Arial", Font.BOLD, 24));
        
        panelSuperior.add(lblMarcador);
        panelSuperior.add(lblEstado);
        panelSuperior.add(lblPalabra);
        
        panelAhorcado = new PanelAhorcado();
        panelAhorcado.paintComponents(getGraphics());
        panelAhorcado.setPreferredSize(new Dimension(200, 200));
        panelAhorcado.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        

        JPanel panelInferior = new JPanel(new BorderLayout());
        
        JPanel panelInfo = new JPanel(new GridLayout(2, 1));
        lblIntentos = new JLabel("", SwingConstants.CENTER);
        lblLetras = new JLabel("", SwingConstants.CENTER);
        panelInfo.add(lblIntentos);
        panelInfo.add(lblLetras);
        
        JPanel panelControles = new JPanel();
        JLabel lblInst = new JLabel("Letra:");
        txtLetra = new JTextField(3);
        txtLetra.setFont(new Font("Arial", Font.BOLD, 16));
        
        btnIntentar = new JButton("Intentar");
        btnIntentar.addActionListener(e -> procesarIntento());
        
        btnSiguiente = new JButton("Siguiente Partida");
        btnSiguiente.addActionListener(e -> siguientePartida());
        btnSiguiente.setVisible(false);
        
        panelControles.add(lblInst);
        panelControles.add(txtLetra);
        panelControles.add(btnIntentar);
        panelControles.add(btnSiguiente);
        
        panelInferior.add(panelInfo, BorderLayout.NORTH);
        panelInferior.add(panelControles, BorderLayout.SOUTH);
        
        add(panelSuperior, BorderLayout.NORTH);
        add(panelAhorcado, BorderLayout.CENTER);
        add(panelInferior, BorderLayout.SOUTH);
        

        txtLetra.addActionListener(e -> procesarIntento());
        

        pedirPalabra();
    }
    
    
    private void pedirPalabra() {
        String jugadorActual;
        
        if(juego.isTurnoJugador1()) {
        	jugadorActual = juego.getJugador1().getNombre();
        }else {
        	jugadorActual=juego.getJugador2().getNombre();
        }
        
        JPasswordField campo=new JPasswordField();
        
        Object[] dialogo=new Object[] {jugadorActual + ", escribe una palabra:",campo };
       
        int opcion = JOptionPane.showConfirmDialog(this, dialogo,"Palabra secreta",JOptionPane.OK_CANCEL_OPTION,JOptionPane.PLAIN_MESSAGE);
       
        String palabra="";
        
        if(opcion==JOptionPane.OK_OPTION) {
        	palabra=new String(campo.getPassword());
        }
        
        if (palabra == null || palabra.trim().isEmpty()) {
            palabra = "AHORCADO";
        }
        
        juego.nuevaPartida(palabra);
        actualizarPantalla();
    }
    
    private void procesarIntento() {
        String texto = txtLetra.getText().trim().toUpperCase();
        txtLetra.setText("");
        
        if (texto.length() != 1 || !Character.isLetter(texto.charAt(0))) {
            JOptionPane.showMessageDialog(this, "Ingresa una letra válida");
            return;
        }
        
        juego.intentarLetra(texto.charAt(0));
        actualizarPantalla();
        
        if (juego.getPartidaActual().terminada()) {
            finPartida();
        }
    }
    
    private void finPartida() {
        txtLetra.setEnabled(false);
        btnIntentar.setEnabled(false);                
        btnSiguiente.setVisible(true);
        
        Jugador ganador = juego.getPartidaActual().getGanador();
        String mensaje;
        
        if (ganador != null) {
            mensaje = ganador.getNombre() + " gana!\n" +"Palabra: " + juego.getPartidaActual().getPalabraSecreta();
        } else {
            mensaje = "Error: no hay ganador";
        }
        
        JOptionPane.showMessageDialog(this, mensaje);
        juego.siguientePartida();
        
        if (juego.torneoTerminado()) {
            finTorneo();
        }
    }
    
    private void finTorneo() {
        String resultado = "Torneo terminado!\n\n" +juego.getJugador1().getNombre() + ": " + juego.getJugador1().getVictorias() + " victorias\n" +juego.getJugador2().getNombre() + ": " + juego.getJugador2().getVictorias() + " victorias\n\n" +"Ganador: " + juego.getGanadorTorneo();
        
        JOptionPane.showMessageDialog(this, resultado);
        btnSiguiente.setText("Nuevo Torneo");
        actualizarPantalla();
    }
    
    private void siguientePartida() {
        
        if (btnSiguiente.getText().equals("Nuevo Torneo")) {

            juego.getJugador1().reiniciar();
            juego.getJugador2().reiniciar();
            btnSiguiente.setText("Siguiente Partida");
        }
        
        txtLetra.setEnabled(true);
        btnIntentar.setEnabled(true);
        btnSiguiente.setVisible(false);
        
        pedirPalabra();
    }
    
    private void actualizarPantalla() {
        if (juego.getPartidaActual() == null) { 
        	return;
        	}
        
        lblMarcador.setText(juego.getJugador1().getNombre() + ": " + juego.getJugador1().getVictorias() + "  |  " +juego.getJugador2().getNombre() + ": " + juego.getJugador2().getVictorias());
        

        if (juego.isTurnoJugador1()) {
            lblEstado.setText(juego.getJugador1().getNombre() + " elige - " + juego.getJugador2().getNombre() + " adivina");
        } else {
            lblEstado.setText(juego.getJugador2().getNombre() + " elige - " + juego.getJugador1().getNombre() + " adivina");
        }
        

        lblPalabra.setText(juego.getPartidaActual().getPalabraActual());
        

        lblIntentos.setText("Errores: " + juego.getPartidaActual().getErrores() + "/6");
        lblLetras.setText("Letras usadas: " + juego.getPartidaActual().getLetrasIntentadas());
        

        panelAhorcado.setErrores(juego.getPartidaActual().getErrores());
    }
    
}
