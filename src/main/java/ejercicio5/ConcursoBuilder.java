package ejercicio5;

public class ConcursoBuilder{
    private Concurso concurso;
    private Concurso concursoFinal;
    public ConcursoBuilder(Concurso concurso){
        this.concurso = concurso;
        this.concursoFinal = concurso;
    }
    public ConcursoBuilder inscripcionConEnvioDeEmail(IMailService iMailService){
        var concursoEnvioMsj = new ConcursoEnvioMail(this.concursoFinal,iMailService);
        return this;
    }
    public Concurso Build(){
        return this.concursoFinal;
    }
}
