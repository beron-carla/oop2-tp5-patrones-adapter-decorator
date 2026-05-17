package ejercicio5;

public abstract class ConcursoDecorator implements Concurso {
    Concurso concurso;
    public ConcursoDecorator(Concurso concurso){
        this.concurso = concurso;

    }
}
