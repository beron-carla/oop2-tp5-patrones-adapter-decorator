package ejercicio4decoratorbuilder;

public class ComboFamiliar implements Combo{
    private String descripcion;
    private float precio;

    public ComboFamiliar(String descripcion, float precio){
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
