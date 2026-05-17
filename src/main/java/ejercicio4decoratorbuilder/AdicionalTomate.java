package ejercicio4decoratorbuilder;

public class AdicionalTomate extends ComboDecorator {

    public static final int PRECIO_TOMATE = 50;

    public AdicionalTomate(Combo combo) {
        super(combo);
    }

    @Override
    public float precio() {
        return this.combo.precio() + PRECIO_TOMATE;
    }

    @Override
    public String descripcion() {
        return this.combo.descripcion() +" ,Adicional Tomate";
    }
}
