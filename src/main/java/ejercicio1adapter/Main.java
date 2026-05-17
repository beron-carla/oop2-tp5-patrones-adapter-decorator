package ejercicio1adapter;

public class Main {

    public static void main(String[] args) {
        var taller = new Taller();
        taller.recibirMotor(new MotorComún());
        taller.recibirMotor(new MotorEconomico());
        taller.recibirMotor(new MotorElectricoAdapter(new MotorElectrico()));
        taller.probarMotores();
    }
}
