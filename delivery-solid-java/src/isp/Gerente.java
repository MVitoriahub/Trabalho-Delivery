package isp;

public class Gerente implements Relatorio, GerenciamentoPedidos {
    @Override
    public void gerarRelatorio() {
        System.out.println("Gerente gerando relatório.");
    }

    @Override
    public void gerenciarPedido() {
        System.out.println("Gerente acompanhando pedidos.");
    }
}
