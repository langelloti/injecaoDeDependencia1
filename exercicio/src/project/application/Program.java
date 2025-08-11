package project.application;
import project.services.EmailNotificador;
import project.services.PedidoService;
import project.services.Notificador;
import project.services.SMSNotificador;

public class Program {
    public static void main(String[] args) {

        Notificador notificador = new SMSNotificador();

        PedidoService pedidoService = new PedidoService(notificador);
        pedidoService.processarPedido();
    }
}
