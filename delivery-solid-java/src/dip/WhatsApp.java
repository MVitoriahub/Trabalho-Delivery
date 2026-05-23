package dip;

public class WhatsApp implements CanalNotificacao {
    @Override
    public void enviar(String mensagem) {
        System.out.println("WhatsApp enviado: " + mensagem);
    }
}
