package project.services;

public class EmailNotificador implements Notificador{
    @Override
    public void enviarMensagem(String mensagem) {
        System.out.println("Enviando email: " + mensagem);
    }
}
