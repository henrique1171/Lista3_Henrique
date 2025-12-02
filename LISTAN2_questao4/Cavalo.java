package LISTAN2_questao4;

public class Cavalo extends Animal {
    public Cavalo(String nome, int idade) {
        super(nome, idade);
    }

    @Override
    public void emitirSom() {
        System.out.println("Cavalo: Ihiririii!");
    }

    public void correr() {
        System.out.println(getNome() + " está galopando!");
    }
}