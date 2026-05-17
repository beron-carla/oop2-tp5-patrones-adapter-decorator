package ejercicio1adapter;

public class MotorEconomico implements Motor{
    @Override
    public void arrancar() {
        System.out.println("Motor Económico arrancar");
    }

    @Override
    public void acelerar() {
        System.out.println("Motor Económico acelerar");
    }

    @Override
    public void apagar() {
        System.out.println("Motor Económico apagar");
    }
}
