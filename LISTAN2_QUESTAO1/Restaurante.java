package LISTAN2_QUESTAO1;

import java.util.ArrayList;
import java.util.Scanner;

public class Restaurante {

    private ArrayList<Mesa> mesas;
    private double faturamento;

    public Restaurante() {
        mesas = new ArrayList<>();
        faturamento = 0;
    }

    public void adicionarMesa(Mesa m) {
        mesas.add(m);
    }

    public Mesa buscarMesa(int numero) {
        for (Mesa m : mesas) {
            if (m.getNumero() == numero) {
                return m;
            }
        }
        return null;
    }

    public void fecharMesa(int numero) {
        Mesa m = buscarMesa(numero);
        if (m != null) {
            double total = m.calcularTotal();
            faturamento += total;
            mesas.remove(m);
            System.out.println("Mesa " + numero + " fechada. Total: R$ " + total);
        } else {
            System.out.println("Mesa não encontrada.");
        }
    }

    public double getFaturamento() {
        return faturamento;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Restaurante r = new Restaurante();

        int opcao;

        do {
            System.out.println("\n===== MENU DO RESTAURANTE =====");
            System.out.println("1 - Adicionar nova mesa");
            System.out.println("2 - Adicionar pedido a mesa");
            System.out.println("3 - Fechar mesa");
            System.out.println("4 - Listar mesas ocupadas");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:
                    System.out.print("Número da mesa: ");
                    int numMesa = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nome do cliente: ");
                    String cliente = sc.nextLine();

                    r.adicionarMesa(new Mesa(numMesa, cliente));
                    System.out.println("Mesa adicionada com sucesso!");
                    break;

                case 2:
                    System.out.print("Número da mesa: ");
                    int mesaPedido = sc.nextInt();
                    sc.nextLine();
                    Mesa mesa = r.buscarMesa(mesaPedido);

                    if (mesa != null) {
                        System.out.print("Nome do produto: ");
                        String nomeProd = sc.nextLine();

                        System.out.print("Valor do produto: ");
                        double valorProd = sc.nextDouble();

                        mesa.adicionarPedido(new Pedido(nomeProd, valorProd));
                        System.out.println("Pedido adicionado!");
                    } else {
                        System.out.println("Mesa não encontrada!");
                    }
                    break;

                case 3:
                    System.out.print("Número da mesa a fechar: ");
                    int mesaFechar = sc.nextInt();
                    r.fecharMesa(mesaFechar);
                    break;

                case 4:
                    System.out.println("\nMesas ocupadas:");
                    for (Mesa m : r.mesas) {
                        System.out.println(m);
                    }
                    break;

                case 0:
                    System.out.println("\nEncerrando sistema...");
                    System.out.println("Faturamento total do dia: R$ " + r.getFaturamento());
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}
