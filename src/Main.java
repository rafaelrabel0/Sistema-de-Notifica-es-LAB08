import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Notificacao> canaisDeNotificacao = new ArrayList<>();

        canaisDeNotificacao.add(new EmailNotificacao("usuario@email.com"));
        canaisDeNotificacao.add(new SMSNotificacao("+55 (62) 99999-9999"));
        canaisDeNotificacao.add(new PushNotificacao("a1b2c3d4-e5f6-4a7b-8c9d..."));
        canaisDeNotificacao.add(new EmailNotificacao("admin@sistema.com"));

        System.out.println("--- Disparando Notificações (Polimorfismo) ---");

        String mensagemAlerta = "ALERTA: Manutenção programada para às 23:00.";

        for (Notificacao canal : canaisDeNotificacao) {
            canal.enviar(mensagemAlerta);
        }
    }
}