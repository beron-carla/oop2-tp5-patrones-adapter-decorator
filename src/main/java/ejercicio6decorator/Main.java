package ejercicio6decorator;


public class Main {
    public static void main(String[] args) {
        var torta = new ConBañoChocolate(new TortaChocolate());
        System.out.println(torta.descripcion());

        //solucion con builder
        //y tests
        //el constructor de builder setea que tipo de torta
        //y despues dar opcionalmente decoradores
        //ver ejemplo de Noticia
//con builder solo se exponen los metodos decoradores
    }
}
