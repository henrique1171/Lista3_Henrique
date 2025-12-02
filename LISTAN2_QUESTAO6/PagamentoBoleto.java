package LISTAN2_QUESTAO6;

public class PagamentoBoleto implements Pagamento {

    @Override
    public void processar(double valor) {
        System.out.println("Gerando boleto no valor de: R$ " + valor);
    }
}
