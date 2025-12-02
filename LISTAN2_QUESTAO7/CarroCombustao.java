package LISTAN2_QUESTAO7;

public class CarroCombustao implements Veiculo {

    @Override
    public void acelerar() {
        System.out.println("Carro a combustão acelerando... Vruuumm!");
    }

    @Override
    public void frear() {
        System.out.println("Carro a combustão freando... freios acionados!");
    }
}
