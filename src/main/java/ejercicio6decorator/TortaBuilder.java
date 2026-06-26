package ejercicio6decorator;

public class TortaBuilder {
    private Torta torta;

    public TortaBuilder(Torta torta){
        this.torta = torta;
    }
    public TortaBuilder conBañoDeChocolate(){
        this.torta = new ConBañoChocolate(this.torta);
        return this;
    }
    public TortaBuilder conRocklets(){
        this.torta = new ConRocklets(this.torta);
        return this;
    }
    public Torta build(){
        return this.torta;
    }
}
