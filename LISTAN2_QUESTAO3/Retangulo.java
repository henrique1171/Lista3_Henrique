package LISTAN2_QUESTAO3;

public class Retangulo extends Forma {

    protected float lado;
    protected float altura;

    public Retangulo(float lado, float altura) {
        this.lado = lado;
        this.altura = altura;
    }

    @Override
    public float calcularArea() {
        return lado * altura;
    }

    @Override
    public float calcularPerimetro() {
        return 2 * (lado + altura);
    }

    @Override
    public String toString() {
        return "Retângulo (lado = " + lado + ", altura = " + altura + ")";
    }
}
