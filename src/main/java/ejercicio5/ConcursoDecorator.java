package ejercicio5;

import java.time.LocalDate;

public abstract class ConcursoDecorator implements Concurso {
    Concurso concurso;
    public ConcursoDecorator(Concurso concurso){
        this.concurso = concurso;
    }
    public void nuevaInscripcion(Participante participante, LocalDate fechaInscripcion){
        this.concurso.nuevaInscripcion(participante,fechaInscripcion);
    }
}
