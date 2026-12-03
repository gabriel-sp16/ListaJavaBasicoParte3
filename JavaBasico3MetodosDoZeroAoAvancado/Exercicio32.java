package JavaBasico3MetodosDoZeroAoAvancado;

public class Exercicio32 {
    interface Notificador {
        void enviar(String mensagem);

        default void enviarBoasVindas() {
            enviar("Bem-vindo ao sistema!");
        }
    }

    static class Email implements Notificador {
        @Override
        public void enviar(String mensagem) {
            System.out.println("E-mail: " + mensagem);
        }
    }

    static class SMS implements Notificador {
        @Override
        public void enviar(String mensagem) {
            System.out.println("SMS: " + mensagem);
        }
    }

    public static void main(String[] args) {
        Notificador email = new Email();
        Notificador sms = new SMS();

        email.enviarBoasVindas();
        sms.enviar("Seu código é 4829");
    }
}
