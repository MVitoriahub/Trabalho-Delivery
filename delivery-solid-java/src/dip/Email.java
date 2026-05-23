package dip;

public class Email implements CanalNotificacao {
    @Override
    public void enviar(String mensagem) {
        System.out.println("Email enviado: " + mensagem);
    }
}
