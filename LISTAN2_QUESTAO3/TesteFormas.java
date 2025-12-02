package LISTAN2_QUESTAO3;

import java.util.ArrayList;

public class TesteFormas {

    public static void main(String[] args) {

        ArrayList<Forma> formas = new ArrayList<>();

        formas.add(new Retangulo(3, 4));
        formas.add(new Retangulo(10, 2));

        formas.add(new Quadrado(5));
        formas.add(new Quadrado(8));

        formas.add(new Circulo(2));
        formas.add(new Circulo(7));


        for (Forma f : formas) {
            System.out.println("Forma: " + f.toString());
            System.out.println("Área = " + f.calcularArea());
            System.out.println("Perímetro = " + f.calcularPerimetro());
            System.out.println("------------------------------------");
        }
    }
}
