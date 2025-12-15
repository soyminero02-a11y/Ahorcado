package pkg;

public class Main {

	public static void main(String[] args) {
		System.out.println("Iniciando juego del Ahorcado...");

		VistaAhorcado ventana = new VistaAhorcado();
		ventana.pedirNombres();
		ventana.configurarInterfaz();
		ventana.setVisible(true);
		

	}

}
