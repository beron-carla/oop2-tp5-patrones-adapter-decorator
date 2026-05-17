package ejercicio4decoratorbuilder;

public class main {
    public static void main(String[] args) {

        //usando decoradores
        var pedido1 = new AdicionalTomate(new AdicionalCarne(new ComboBasico("Combo basico", 10000)));
        System.out.println("Pedido: " + pedido1.descripcion() + " - " + "Precio: " + pedido1.precio());
        var pedido2 = new AdicionalQueso(new AdicionalPapas(new AdicionalCarne(new ComboBasico("Combo basico", 100))));
        System.out.println("Pedido: " + pedido2.descripcion() + " - " + " " + "Precio: " + pedido2.precio());

        //usando builder
        var builderPedido1 = new ComboBuilder(new ComboBasico("Combo básico", 10000));
        builderPedido1.conTomate().conCarne();
        System.out.println(builderPedido1.build().descripcion() + builderPedido1.build().precio());
    }
}
