package ejercicio6decorator;

public class ConBañoChocolate extends TortaDecorator{

    public static final float PORCENTAJE = 0.15F;

    public ConBañoChocolate(Torta torta) {
        super(torta);
    }

    @Override
    public float precio() {
        return super.precio() + super.precio() * PORCENTAJE;
    }

    @Override
    public String descripcion() {
        return super.descripcion() + "" +
                "- Con baño de chocolate.";
    }
}
