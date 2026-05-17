package ejercicio3decorator;

import java.io.File;

public class Main {
    public static void main(String[] args) {

        ReporteConVerificacion reporteConVerificacion = new ReporteConVerificacion(new ReporteBase("Ventas", new TextoPlanoExporter()));
        reporteConVerificacion.export(new File("ventas.txt"));
    }
}
