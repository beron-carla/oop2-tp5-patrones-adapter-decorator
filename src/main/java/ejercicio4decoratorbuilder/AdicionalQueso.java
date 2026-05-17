package ejercicio4decoratorbuilder;

public class AdicionalQueso extends ComboDecorator {

    public static final int PRECIO_ADICIONAL_QUESO = 1100;

    public AdicionalQueso(Combo combo) {
        super(combo);
    }

    @Override
    public float precio() {
        return this.combo.precio() + PRECIO_ADICIONAL_QUESO;
    }

    @Override
    public String descripcion() {
        return this.combo.descripcion() +" ,Adicional Queso";
    }
}
