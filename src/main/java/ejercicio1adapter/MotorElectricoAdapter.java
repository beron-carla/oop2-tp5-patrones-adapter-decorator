package ejercicio1adapter;

public class MotorElectricoAdapter implements Motor {
   private MotorElectrico motorElectrico;

   public MotorElectricoAdapter(MotorElectrico motorElectrico){
       this.motorElectrico = motorElectrico;
   }
    @Override
    public void arrancar() {
        motorElectrico.conectarActivar();
    }

    @Override
    public void acelerar() {
       motorElectrico.moverMasRapido();
    }

    @Override
    public void apagar() {
       motorElectrico.detenerDesconectar();
    }
}
