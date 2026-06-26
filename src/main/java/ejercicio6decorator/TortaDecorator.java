package ejercicio6decorator;

public abstract class TortaDecorator implements Torta{
    Torta torta;
    public TortaDecorator(Torta torta){
        this.torta = torta;
    }
    public float precio(){
        return this.torta.precio();
    }
    public String descripcion(){
        return this.torta.descripcion();
    }

}
