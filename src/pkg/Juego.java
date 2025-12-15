package pkg;

public class Juego {
    private Jugador jugador1;
    private Jugador jugador2;
    private Partida partidaActual;
    private boolean turnoJugador1;
    private int partidasTotales;
    
    public Juego(String nombre1, String nombre2) {
        jugador1 = new Jugador(nombre1);
        jugador2 = new Jugador(nombre2);
        turnoJugador1 = true;
        partidasTotales = 0;
    }
    
    public void nuevaPartida(String palabra) {
        if (turnoJugador1) {
            partidaActual = new Partida(jugador1, jugador2);
        } else {
            partidaActual = new Partida(jugador2, jugador1);
        }
        
        partidaActual.iniciar(palabra);
    }
    
    public boolean intentarLetra(char letra) {
        return partidaActual.intentarLetra(letra);
    }
    
    public void siguientePartida() {
        
        if (partidaActual.terminada()) {
            Jugador ganador = partidaActual.getGanador();
            if (ganador != null) {
                ganador.sumarVictoria();
            }
        }
        
        turnoJugador1 = !turnoJugador1;
        partidasTotales++;
    }
    
    public boolean torneoTerminado() {
        return partidasTotales >= 5 || jugador1.getVictorias() >= 3 || jugador2.getVictorias() >= 3;
    }
    
    public String getGanadorTorneo() {
        if (jugador1.getVictorias() > jugador2.getVictorias()) {
            return jugador1.getNombre();
        } else if (jugador2.getVictorias() > jugador1.getVictorias()) {
            return jugador2.getNombre();
        } else {
            return "Empate";
        }
    }
    

    public Partida getPartidaActual() {
        return partidaActual;
    }
    
    public Jugador getJugador1() {
        return jugador1;
    }
    
    public Jugador getJugador2() {
        return jugador2;
    }
    
    public boolean isTurnoJugador1() {
        return turnoJugador1;
    }
    
    public int getPartidasTotales() {
        return partidasTotales;
    }
}
