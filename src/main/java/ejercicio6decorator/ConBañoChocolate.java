package ejercicio6decorator;

public class ConBañoChocolate extends TortaDecorator{

    public static final float PORCENTAJE = 0.15F;

    public ConBañoChocolate(Torta torta) {
        super(torta);
    }

    @Override
    public float precio() {
        return torta.precio() + torta.precio() * PORCENTAJE;
    }

    @Override
    public String descripcion() {
        return torta.descripcion() + "" +
                "- Con baño de chocolate.";
    }
}
