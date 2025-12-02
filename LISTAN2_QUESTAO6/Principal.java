package LISTAN2_QUESTAO6;

import java.util.ArrayList;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Pagamento> pagamentos = new ArrayList<>();
        ArrayList<Double> valores = new ArrayList<>();

        int opcao;

        do {
            System.out.println("\n--- Menu de Pagamentos ---");
            System.out.println("1 - Pagamento com Cartão de Crédito");
            System.out.println("2 - Pagamento com Boleto");
            System.out.println("0 - Processar todos e sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();

            if (opcao == 1 || opcao == 2) {
                System.out.print("Digite o valor do pagamento: ");
                double valor = sc.nextDouble();

                if (opcao == 1) {
                    pagamentos.add(new PagamentoCartaoCredito());
                } else {
                    pagamentos.add(new PagamentoBoleto());
                }

                valores.add(valor);
                System.out.println("Pagamento registrado!");
            }

        } while (opcao != 0);

        System.out.println("\n=== Processando todos os pagamentos ===");
        for (int i = 0; i < pagamentos.size(); i++) {
            pagamentos.get(i).processar(valores.get(i)); // polimorfismo
        }

        System.out.println("Fim do programa.");
        sc.close();
    }
}
