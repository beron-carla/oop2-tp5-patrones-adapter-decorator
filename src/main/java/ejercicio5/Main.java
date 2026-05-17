package ejercicio5;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        //usando decoradores
        Participante participante = new Participante(1, "Carla", "32456789", "alracnoreb@gmail.com");
        LocalDate fechaInicio = LocalDate.of(2026, 2, 11);
        LocalDate fechaFin = LocalDate.of(2026, 2, 15);
        var servicioEmail = new ServiceMailSimulator();
        Concurso concurso = new ConcursoEnvioMail(new ConcursoBasico(1,"Concurso A", fechaInicio, fechaFin), servicioEmail);
        concurso.nuevaInscripcion(participante, fechaInicio);

    }
}
