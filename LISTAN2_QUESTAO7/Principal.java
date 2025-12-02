package LISTAN2_QUESTAO7;

import java.util.ArrayList;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Veiculo> veiculos = new ArrayList<>();

        int opcao;

        System.out.println("Quantos veículos deseja cadastrar?");
        int quantidade = sc.nextInt();

        for (int i = 0; i < quantidade; i++) {

            System.out.println("\nEscolha o tipo de veículo:");
            System.out.println("1 - Carro a Combustão");
            System.out.println("2 - Carro Elétrico");
            System.out.print("Opção: ");
            opcao = sc.nextInt();

            if (opcao == 1) {
                veiculos.add(new CarroCombustao());
                System.out.println("Carro a combustão adicionado!");
            }
            else if (opcao == 2) {
                veiculos.add(new CarroEletrico());
                System.out.println("Carro elétrico adicionado!");
            }
            else {
                System.out.println("Opção inválida! Adicionando carro a combustão por padrão.");
                veiculos.add(new CarroCombustao());
            }
        }

        System.out.println("\n=== Processando Veículos ===");

        for (Veiculo v : veiculos) {

            v.acelerar();
            v.frear();

            if (v instanceof CarroEletrico) {
                Eletrico e = (Eletrico) v;
                e.carregarBateria(50);
            }

            System.out.println("-------------------------------------");
        }

        sc.close();
    }
}
