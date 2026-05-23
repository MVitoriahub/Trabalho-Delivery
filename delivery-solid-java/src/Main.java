import srp.*;
import ocp.*;
import lsp.*;
import isp.*;
import dip.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SRP ===");
        PedidoService pedidoService = new PedidoService();
        Pedido pedido = pedidoService.criarPedido("Mariana", "Pizza Calabresa", 45.00);

        PedidoRepository pedidoRepository = new PedidoRepository();
        PedidoRelatorio pedidoRelatorio = new PedidoRelatorio();

        pedidoRepository.salvar(pedido);
        pedidoRelatorio.exibir(pedido);

        System.out.println("\n=== OCP ===");
        ProcessadorPagamento processador = new ProcessadorPagamento();

        Pagamento pagamentoCartao = new PagamentoCartao();
        Pagamento pagamentoPix = new PagamentoPix();
        Pagamento pagamentoDinheiro = new PagamentoDinheiro();

        processador.processar(pagamentoCartao, 45.00);
        processador.processar(pagamentoPix, 45.00);
        processador.processar(pagamentoDinheiro, 45.00);

        System.out.println("\n=== LSP ===");
        Cardapio cardapio = new Cardapio();

        Produto pizza = new Pizza("Pizza Mussarela", 40.00);
        Produto hamburguer = new Hamburguer("Hambúrguer Artesanal", 30.00);
        Produto bebida = new Bebida("Refrigerante", 8.00);

        cardapio.mostrarProduto(pizza);
        cardapio.mostrarProduto(hamburguer);
        cardapio.mostrarProduto(bebida);

        System.out.println("\n=== ISP ===");
        Atendente atendente = new Atendente();
        Entregador entregador = new Entregador();
        Gerente gerente = new Gerente();

        atendente.gerenciarPedido();
        atendente.enviarNotificacao("Pedido confirmado.");

        entregador.gerenciarEntrega();
        entregador.enviarNotificacao("Nova entrega disponível.");

        gerente.gerarRelatorio();
        gerente.gerenciarPedido();

        System.out.println("\n=== DIP ===");
        CanalNotificacao email = new Email();
        CanalNotificacao sms = new Sms();
        CanalNotificacao whatsapp = new WhatsApp();

        SistemaNotificacao sistemaEmail = new SistemaNotificacao(email);
        SistemaNotificacao sistemaSms = new SistemaNotificacao(sms);
        SistemaNotificacao sistemaWhatsApp = new SistemaNotificacao(whatsapp);

        sistemaEmail.notificarCliente("Seu pedido saiu para entrega.");
        sistemaSms.notificarCliente("Seu pedido chegou.");
        sistemaWhatsApp.notificarCliente("Obrigado por comprar conosco!");
    }
}
