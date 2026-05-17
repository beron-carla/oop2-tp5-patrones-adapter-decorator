package ejercicio4decoratorbuilder;

public class ComboBuilder {
    private Combo combo;
    private Combo comboFinal;
    public ComboBuilder(Combo combo){
        this.combo = combo;
        this.comboFinal = combo;
    }
    public ComboBuilder conTomate(){
        this.comboFinal = new AdicionalTomate(this.comboFinal);
        return this;
    }
    public ComboBuilder conQueso(){
        this.comboFinal = new AdicionalTomate(this.comboFinal);
        return this;
    }
    public ComboBuilder conPapas(){
        this.comboFinal = new AdicionalPapas(this.comboFinal);
        return this;
    }
    public ComboBuilder conCarne(){
        this.comboFinal = new AdicionalCarne(this.comboFinal);
        return this;
    }
    public Combo build(){
        return this.comboFinal;
    }
}
