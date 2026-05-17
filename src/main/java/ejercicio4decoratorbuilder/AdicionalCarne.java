package ejercicio4decoratorbuilder;


public class AdicionalCarne extends ComboDecorator {

    public static final int PRECIO_CARNE = 1000;

    public AdicionalCarne(Combo combo) {
        super(combo);
    }

    @Override
    public float precio() {
        return this.combo.precio() + PRECIO_CARNE;
    }

    @Override
    public String descripcion() {
        return this.combo.descripcion() +" ,Adicional Carne";
    }
}
