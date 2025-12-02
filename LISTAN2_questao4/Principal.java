package LISTAN2_questao4;

public class Principal {
    public static void main(String[] args) {

        Animal a1 = new Cachorro("Rex", 3);
        Animal a2 = new Cavalo("Trovão", 5);
        Animal a3 = new Preguica("Lenta", 8);

        a1.emitirSom();
        a2.emitirSom();
        a3.emitirSom();

        Veterinario vet = new Veterinario();
        vet.examinar(a1);
        vet.examinar(a2);
        vet.examinar(a3);

        Zoologico zoo = new Zoologico();
        zoo.percorrerJaulas();
    }
}