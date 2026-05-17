package ejercicio3decorator;

import java.io.File;

public interface ReportExporter {
    void write(String content, File file);
}
