package ejercicio3decorator;

import java.io.File;

public abstract class ReporteDecorator implements Reporte{
    protected Reporte reporte;
    public ReporteDecorator(Reporte reporte){
        this.reporte = reporte;
    }
    @Override
    public void export(File file) {
        reporte.export(file);
    }
}
