package pkg;

import javax.swing.*;
import java.awt.*;

public class PanelAhorcado extends JPanel {
    private int errores = 0;
    
    public PanelAhorcado() {
        setPreferredSize(new Dimension(300, 250));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createLineBorder(Color.BLACK));
    }
    
    public void setErrores(int errores) {
        this.errores = errores;
        repaint();  
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        dibujarAhorcado(g);
    }
    
    private void dibujarAhorcado(Graphics g) {
        g.setColor(Color.BLACK);
        

        g.drawLine(50, 200, 150, 200);  // base
        g.drawLine(100, 200, 100, 50);  // poste
        g.drawLine(100, 50, 160, 50);   // travesaño
        g.drawLine(160, 50, 160, 80);   // cuerda
        

        if (errores >= 1) g.drawOval(155, 80, 10, 10);    // cabeza
        if (errores >= 2) g.drawLine(160, 90, 160, 130);  // cuerpo
        if (errores >= 3) g.drawLine(160, 100, 140, 120); // brazo izq
        if (errores >= 4) g.drawLine(160, 100, 180, 120); // brazo der
        if (errores >= 5) g.drawLine(160, 130, 145, 160); // pierna izq
        if (errores >= 6) g.drawLine(160, 130, 175, 160); // pierna der
    }
}
