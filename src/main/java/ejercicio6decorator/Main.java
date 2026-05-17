package ejercicio6decorator;

import javax.swing.plaf.synth.SynthTextAreaUI;

public class Main {
    public static void main(String[] args) {
        var torta = new ConBañoChocolate(new TortaChocolate());
        System.out.println(torta.descripcion());

    }
}
