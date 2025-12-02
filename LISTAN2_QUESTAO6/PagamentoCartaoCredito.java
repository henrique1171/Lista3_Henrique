package LISTAN2_QUESTAO6;

public class PagamentoCartaoCredito implements Pagamento {

    @Override
    public void processar(double valor) {
        System.out.println("Processando pagamento no cartão de crédito. Valor: R$ " + valor);
    }
}
