package ejercicio3decorator;

import java.io.File;

class ReporteBase implements Reporte{

    private String reporte;
    private ReportExporter exporter;

    public ReporteBase(String reporte, ReportExporter exporter) {
        this.reporte = reporte;
        this.exporter = exporter;
    }
    @Override
    public void export(File file) {
        exporter.write(reporte, file);
        // Exportar el reporte a un archivo.
        //no conoce el formato

    }
}
