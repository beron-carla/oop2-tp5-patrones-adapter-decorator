package ejercicio4decoratorbuilder;

public class ComboEspecial implements Combo{
    private String descripcion;
    private float precio;

    public ComboEspecial(String descripcion, float precio){
        this.descripcion = descripcion;
        this.precio = precio;
    }
    @Override
    public float precio() {
        return this.precio;
    }

    @Override
    public String descripcion() {
        return this.descripcion;
    }
}