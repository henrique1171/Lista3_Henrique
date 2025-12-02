package LISTAN2_QUESTAO7;

public class CarroEletrico implements Veiculo, Eletrico {

    @Override
    public void acelerar() {
        System.out.println("Carro elétrico acelerando silenciosamente...");
    }

    @Override
    public void frear() {
        System.out.println("Carro elétrico freando com regeneração de energia.");
    }

    @Override
    public void carregarBateria(int porcentagem) {
        System.out.println("Carregando bateria: " + porcentagem + "%");
    }
}
