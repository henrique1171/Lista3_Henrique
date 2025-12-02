package LISTAN2_QUESTAO3;

public class Quadrado extends Retangulo {

    public Quadrado(float lado) {
        super(lado, lado);
    }

    @Override
    public String toString() {
        return "Quadrado (lado = " + lado + ")";
    }
}
