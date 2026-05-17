package ejercicio1adapter;

public class MotorComún implements Motor{
    @Override
    public void arrancar() {
        System.out.println("Motor Común arrancar");
    }

    @Override
    public void acelerar() {
        System.out.println("Motor Común acelerar");
    }

    @Override
    public void apagar() {
        System.out.println("Motor Común apagar");
    }
}
