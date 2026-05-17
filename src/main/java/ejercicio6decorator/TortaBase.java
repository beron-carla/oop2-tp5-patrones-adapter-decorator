package ejercicio6decorator;

public abstract class TortaBase implements Torta{

    private final float COSTO = 10;
    public float precio() {
        return COSTO;
    }
    public abstract String descripcion();
}
