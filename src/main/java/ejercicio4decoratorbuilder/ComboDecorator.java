package ejercicio4decoratorbuilder;

public abstract class ComboDecorator implements Combo{
    protected Combo combo;

    public ComboDecorator(Combo combo){
        this.combo = combo;
    }
    @Override
    public String descripcion(){
        return combo.descripcion(); //solo ComboDecorator delega en combo, luego llaman a super
    }

}
