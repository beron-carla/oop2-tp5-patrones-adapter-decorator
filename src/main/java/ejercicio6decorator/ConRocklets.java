package ejercicio6decorator;

public class ConRocklets extends TortaDecorator{

    public static final float PORCENTAJE = 0.05F;

    public ConRocklets(Torta torta) {
        super(torta);
    }

    @Override
    public float precio() {
        return torta.precio() + torta.precio() * PORCENTAJE;
    }

    @Override
    public String descripcion() {
        return this.descripcion() + "" +
                "- Con rocklets.";
    }
}
