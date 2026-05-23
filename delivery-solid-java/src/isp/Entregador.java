package isp;

public class Entregador implements GerenciamentoEntregas, Notificacao {
    @Override
    public void gerenciarEntrega() {
        System.out.println("Entregador gerenciando entrega.");
    }

    @Override
    public void enviarNotificacao(String mensagem) {
        System.out.println("Entregador recebeu notificação: " + mensagem);
    }
}
