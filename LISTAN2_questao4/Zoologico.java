package LISTAN2_questao4;

public class Zoologico {
    private Animal[] jaulas = new Animal[10];

    public Zoologico() {
        jaulas[0] = new Cachorro("Rex", 3);
        jaulas[1] = new Cavalo("Trovão", 5);
        jaulas[2] = new Preguica("Lenta", 8);
        jaulas[3] = new Cachorro("Bob", 2);
        jaulas[4] = new Cavalo("Relâmpago", 4);
        jaulas[5] = new Preguica("Moleza", 7);
        jaulas[6] = new Cachorro("Max", 1);
        jaulas[7] = new Cavalo("Furacão", 6);
        jaulas[8] = new Preguica("Calma", 10);
        jaulas[9] = new Cachorro("Thor", 4);
    }

    public void percorrerJaulas() {
        for (Animal animal : jaulas) {
            System.out.println("\nJaula com: " + animal.getNome());
            animal.emitirSom();

            if (animal instanceof Cachorro) {
                ((Cachorro) animal).correr();
            }
            else if (animal instanceof Cavalo) {
                ((Cavalo) animal).correr();
            }
            else if (animal instanceof Preguica) {
                ((Preguica) animal).subirArvore();
            }
        }
    }
}