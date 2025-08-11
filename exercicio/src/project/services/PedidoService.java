package project.services;

public class PedidoService {
    private Notificador notificador;

    public PedidoService(Notificador notificador) {
        this.notificador = notificador;
    }

    public void setNotificador(Notificador notificador) {
        this.notificador = notificador;
    }

    public void processarPedido(){
        notificador.enviarMensagem("Pedido processado com sucesso!");
    }
}
