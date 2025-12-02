package LISTAN2_QUESTAO5;

public class Email implements Mensagem {

    @Override
    public void enviar(String texto) {
        System.out.println("Enviando e-mail: " + texto);
    }
}
