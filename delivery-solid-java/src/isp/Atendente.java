package isp;

public class Atendente implements GerenciamentoPedidos, Notificacao {
    @Override
    public void gerenciarPedido() {
        System.out.println("Atendente gerenciando pedido.");
    }

    @Override
    public void enviarNotificacao(String mensagem) {
        System.out.println("Atendente enviando notificação: " + mensagem);
    }
}
