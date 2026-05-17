package ejercicio1adapter;

import java.util.ArrayList;
import java.util.List;

public class Taller {
    private List<Motor> motores;

    public Taller(){
        motores = new ArrayList<>();
    }

    public void recibirMotor(Motor motor){
        motores.add(motor);
    }

    public void probarMotores(){
        for (Motor motor : motores){
            motor.arrancar();
            motor.acelerar();
            motor.apagar();
        }
    }
}
