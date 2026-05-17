package ejercicio5;

public class ServiceMailSimulator implements IMailService{
    @Override
    public void enviarCorreo(String destinatario, String asunto, String mensaje) {
        System.out.println("Asunto: " + asunto + " - " +"Fue enviado exitosamente.");
    }
}
