package ejercicio3decorator;

import java.io.File;

class ReporteConVerificacion extends ReporteDecorator{
    public static final String FILE_ES_NULL_NO_PUEDO_EXPORTAR = "File es NULL; no puedo exportar...";
    public static final String EL_ARCHIVO_YA_EXISTE = "El archivo ya existe...";
    private String reporte;
    private ReportExporter exporter;

    public ReporteConVerificacion(Reporte reporte) {
        super(reporte);
    }


    @Override
    public void export(File file) {
        verificar(file);
        super.export(file);


    }

    private static void verificar(File file) {
        if (file == null) {
            throw new IllegalArgumentException(
                    FILE_ES_NULL_NO_PUEDO_EXPORTAR
            );
        }
        if (file.exists()) {
            throw new IllegalArgumentException(
                    EL_ARCHIVO_YA_EXISTE
            );
        }
    }
}