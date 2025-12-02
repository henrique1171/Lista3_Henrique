package LISTAN2_questao4;

public class Cachorro extends Animal {
    public Cachorro(String nome, int idade) {
        super(nome, idade);
    }

    @Override
    public void emitirSom() {
        System.out.println("Cachorro: Au Au!");
    }

    public void correr() {
        System.out.println(getNome() + " está correndo!");
    }
}
