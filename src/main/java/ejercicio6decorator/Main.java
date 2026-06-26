package ejercicio6decorator;


public class Main {
    public static void main(String[] args) {
        //con decorator
        var torta = new ConBañoChocolate(new TortaChocolate());
        System.out.println(torta.descripcion());

        //con builder
        var tortaRocklets = new TortaBuilder(new TortaChocolate()).conRocklets().build();
        System.out.println(tortaRocklets.descripcion());
    }
}
