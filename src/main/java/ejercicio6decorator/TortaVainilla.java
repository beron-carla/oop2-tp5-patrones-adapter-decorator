package ejercicio6decorator;

public class TortaVainilla extends TortaBase {
    @Override
    public float precio(){
        return this.precio() * 2;
    }
    @Override
    public String descripcion() {
        return "Torta de bizcochuelo sabor chocolate";
    }
}
