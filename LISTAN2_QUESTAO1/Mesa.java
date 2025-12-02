package LISTAN2_QUESTAO1;

import java.util.ArrayList;

public class Mesa {
    private int numero;
    private String cliente;
    private ArrayList<Pedido> pedidos;

    public Mesa(int numero, String cliente) {
        this.numero = numero;
        this.cliente = cliente;
        this.pedidos = new ArrayList<>();
    }

    public int getNumero() {
        return numero;
    }

    public String getCliente() {
        return cliente;
    }

    public void adicionarPedido(Pedido p) {
        pedidos.add(p);
    }

    public double calcularTotal() {
        double total = 0;
        for (Pedido p : pedidos) {
            total += p.getValor();
        }
        return total;
    }

    @Override
    public String toString() {
        return "Mesa " + numero + " | Cliente: " + cliente + " | Pedidos: " + pedidos.size();
    }
}

