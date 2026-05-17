package ejercicio5;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ConcursoBasico implements Concurso {
    public static final String FECHA_NULA= "La fecha no puede ser null";
    public static final String FECHA_INICIO_INCORRECTA= "La fecha de inicio es incorrecta";
    public static final String FECHA_FIN_INCORRECTA= "La fecha de fin es incorrecta";
    public static final String FECHA_FUERA_DE_RANGO= "La fecha de inscripción está fuera de rango";

    private String nombre;
    private int idConcurso;
    private List<Participante> inscriptos;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;


    public ConcursoBasico (int id, String nombre, LocalDate fechaInicio, LocalDate fechaFin){
        if (fechaNull(fechaFin) || fechaNull(fechaInicio)){
            throw new RuntimeException(FECHA_NULA);
        }
        if (fechaInicio.isAfter(fechaFin)){
            throw new RuntimeException(FECHA_INICIO_INCORRECTA);
        }
        if (fechaFin.isBefore(fechaInicio)){
            throw new RuntimeException(FECHA_FIN_INCORRECTA);
        }
        this.idConcurso = id;
        this.inscriptos = new ArrayList<>();
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.nombre= nombre;


    }

    private boolean participanteInscripto(Participante participante){
        return this.inscriptos.contains(participante);
    }

    public void nuevaInscripcion(Participante participante, LocalDate fechaInscripcion){
        if (validarFechas(fechaInscripcion)){
            throw new RuntimeException(FECHA_FUERA_DE_RANGO);
        }
        if (!participanteInscripto(participante)){
            this.inscriptos.add(participante);
            participante.fechaDeInscripcion(fechaInscripcion);
            gestionarPuntos(participante, fechaInscripcion);
    }}

    private boolean validarFechas(LocalDate fechaInscripcion){
        return fechaInscripcion.isBefore(this.fechaInicio) || fechaInscripcion.isAfter(this.fechaFin);
    }

    private void gestionarPuntos(Participante participante, LocalDate fechaInscripcion){
        if(this.fechaInicio.isEqual(participante.fechaInscripcion)){
            participante.sumarPuntos();
        }
    }

    private boolean fechaNull(LocalDate fecha) {
        return fecha == null;
    }
    public int cantidadInscriptos(){
        return this.inscriptos.size();
    }
}

