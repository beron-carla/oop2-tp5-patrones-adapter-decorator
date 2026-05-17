package ejercicio3decorator;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;

public class TextoPlanoExporter implements ReportExporter {

    public static final String ERROR_AL_EXPORTAR = "Error al exportar";

    @Override
    public void write(String content, File file) {
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(file))){
            writer.write(content);
        } catch (Exception e){
            throw  new RuntimeException(ERROR_AL_EXPORTAR);
        }
    }
}
