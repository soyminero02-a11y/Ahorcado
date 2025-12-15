package pkg;

import java.util.HashSet;

public class Partida {
    private String palabraSecreta;
    private char[] palabraActual;
    private HashSet<Character> letrasIntentadas;
    private int errores;
    private Jugador elegidor;
    private Jugador adivinador;
    
    public Partida(Jugador elegidor, Jugador adivinador) {
        this.elegidor = elegidor;
        this.adivinador = adivinador;
        this.letrasIntentadas = new HashSet<>();
        this.errores = 0;
    }
    
    public void iniciar(String palabra) {
        palabraSecreta = palabra.toUpperCase();
        palabraActual = new char[palabraSecreta.length()];
        for (int i = 0; i < palabraActual.length; i++) {
            palabraActual[i] = '_';
        }
        letrasIntentadas.clear();
        errores = 0;
    }
    
    public boolean intentarLetra(char letra) {
        letra = Character.toUpperCase(letra);
        
        if (letrasIntentadas.contains(letra)) {
            return false;
        }else {
        
        letrasIntentadas.add(letra);
        boolean acierto = false;
        
        for (int i = 0; i < palabraSecreta.length(); i++) {
            if (palabraSecreta.charAt(i) == letra) {
                palabraActual[i] = letra;
                acierto = true;
            }
        }
        
        if (!acierto) {
            errores++;
        }
        
        return acierto;
        }
    }
    
    public boolean palabraCompletada() {
        for (char c : palabraActual) {
            if (c == '_') {
                return false;
            }
        }
        return true;
    }
    
    public boolean terminada() {
        if(palabraCompletada() || errores >= 6) {
        	return true;
        }else {
        	return false;
        }
    }
    
    public Jugador getGanador() {
        if (palabraCompletada()) {
            return adivinador;
        } else if (errores >= 6) {
            return elegidor;
        }
        return null;
    }
    
    // Getters simples
    public String getPalabraActual() {
        String resultado = "";
        for (int i = 0; i < palabraActual.length; i++) {
            resultado += palabraActual[i];
            if (i < palabraActual.length - 1) {
                resultado += " ";
            }
        }
        return resultado;
    }
    
    public String getLetrasIntentadas() {
        String resultado = "";
        for (char c : letrasIntentadas) {
            resultado += c + " ";
        }
        return resultado.trim();
    }
    
    public int getErrores() {
        return errores;
    }
    
    public String getPalabraSecreta() {
        return palabraSecreta;
    }
    
    public Jugador getElegidor() {
        return elegidor;
    }
    
    public Jugador getAdivinador() {
        return adivinador;
    }
}
