package ejercicio6decorator;

public class TortaVainilla extends TortaBase {
    public static final int INT = 2;

    @Override
    public float precio(){
        return this.precio() * INT;
    }
    @Override
    public String descripcion() {
        return "Torta de bizcochuelo sabor chocolate";
    }
}

