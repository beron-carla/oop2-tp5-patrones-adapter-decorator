package ejercicio4decoratorbuilder;


public class AdicionalPapas extends ComboDecorator {

    public static final int PRECIO_PAPAS = 100;

    public AdicionalPapas(Combo combo) {
        super(combo);
    }

    @Override
    public float precio() {
        return this.combo.precio() + PRECIO_PAPAS;
    }

    @Override
    public String descripcion() {
        return this.combo.descripcion() +" ,Adicional Papas";
    }
}
