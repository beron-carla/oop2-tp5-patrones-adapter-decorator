package ejercicio6decorator;

public class ConRocklets extends TortaDecorator{

    public static final float PORCENTAJE = 0.05F;

    public ConRocklets(Torta torta) {
        super(torta);
    }

    @Override
    public float precio() {
        return super.precio() + super.precio() * PORCENTAJE;
    }

    @Override
    public String descripcion() {
        return super.descripcion() + "" +
                "- Con rocklets.";
    }
}
