package LISTAN2_questao2;

public class Teste {
    public static void main(String[] args) {

        Cliente c = new Cliente();
        c.setNome("Lucas");
        c.setIdade(30);
        c.setSexo("M");
        c.setValorDivida(1500);
        c.setAnoNasc(1994);
        System.out.println("--- CLIENTE ---");
        System.out.println(c);

        Gerente g = new Gerente();
        g.setNome("Marcos");
        g.setIdade(40);
        g.setMatricula("G123");
        g.setSalario(8000);
        g.setNomeGerencia("Vendas");
        System.out.println("\n--- GERENTE ---");
        System.out.println(g);

        Vendedor v = new Vendedor();
        v.setNome("Ana");
        v.setIdade(29);
        v.setMatricula("V567");
        v.setSalario(3500);
        v.setValorVendas(50000);
        v.setQtdVendas(120);
        System.out.println("\n--- VENDEDOR ---");
        System.out.println(v);
    }
}