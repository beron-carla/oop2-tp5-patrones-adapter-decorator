package ejercicio5;

import java.time.LocalDate;

public class ConcursoEnvioMail extends ConcursoDecorator{
    IMailService servicioEmail;
    public ConcursoEnvioMail(Concurso concurso, IMailService servicioEmail) {
        super(concurso);
        this.servicioEmail = servicioEmail;
    }

    @Override
    public void nuevaInscripcion(Participante participante, LocalDate fechaInscripcion) {
        super.concurso.nuevaInscripcion(participante, fechaInscripcion);
        servicioEmail.enviarCorreo(participante.email, "Inscripcion","Su inscripción al concurso fue exitosa.");
    }
}
