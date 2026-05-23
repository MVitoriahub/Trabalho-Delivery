package dip;

public class SistemaNotificacao {
    private CanalNotificacao canalNotificacao;

    public SistemaNotificacao(CanalNotificacao canalNotificacao) {
        this.canalNotificacao = canalNotificacao;
    }

    public void notificarCliente(String mensagem) {
        canalNotificacao.enviar(mensagem);
    }
}
