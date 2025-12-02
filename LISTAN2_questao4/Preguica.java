package LISTAN2_questao4;

public class Preguica extends Animal {
    public Preguica(String nome, int idade) {
        super(nome, idade);
    }

    @Override
    public void emitirSom() {
        System.out.println("Preguiça: som lento");
    }

    public void subirArvore() {
        System.out.println(getNome() + " está subindo na árvore bem devagar...");
    }
}