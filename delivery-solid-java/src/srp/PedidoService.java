package srp;

public class PedidoService {
    public Pedido criarPedido(String cliente, String produto, double valor) {
        return new Pedido(cliente, produto, valor);
    }
}
