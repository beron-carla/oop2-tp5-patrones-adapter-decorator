package ejercicio6decorator;

public abstract class TortaDecorator implements Torta{
    Torta torta;
    public TortaDecorator(Torta torta){
        this.torta = torta;
    }

}
