package ejercicio2adapter;

import java.awt.*;

public class PanelAdapter implements Panel {
    private Graphics2D graphics2D;

    public PanelAdapter(Graphics2D graphics2D){
        this.graphics2D = graphics2D;
    }
    @Override
    public void dibujarCirculo(int x, int y, int width, int height) {
        graphics2D.drawOval(x,y,width,height);
    }

    @Override
    public void dibujarLinea(int x1, int y1, int x2, int y2) {
        graphics2D.drawLine(x1, y1, x2, y2);
    }

    @Override
    public void dibujarTexto(String str, int x, int y) {
        graphics2D.drawString(str, x, y);

    }
}
