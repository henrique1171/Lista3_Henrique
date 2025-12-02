package LISTAN2_questao2;

public class Vendedor extends Empregado {
    private double valorVendas;
    private int qtdVendas;

    public double getValorVendas() { return valorVendas; }
    public void setValorVendas(double valorVendas) { this.valorVendas = valorVendas; }

    public int getQtdVendas() { return qtdVendas; }
    public void setQtdVendas(int qtdVendas) { this.qtdVendas = qtdVendas; }

    @Override
    public String toString() {
        return super.toString() +
                "\nValor total de vendas: " + valorVendas +
                "\nQuantidade de vendas: " + qtdVendas;
    }
}