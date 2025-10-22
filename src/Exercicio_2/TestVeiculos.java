package src.Exercicio_2;

public class TestVeiculos {

    public static void main(String[] args) {
        Carro carro = new Carro("Fiesta", 10.0);
        Moto moto = new Moto("CG 160", 5.0);

        System.out.println("--- Testando Carro ---");
        carro.acelerar();
        carro.acelerar();
        carro.frear();
        carro.abastecer(20);
        carro.acelerar();

        System.out.println();
        System.out.println("--- Testando Moto ---");
        moto.acelerar();
        moto.frear();
        moto.abastecer(3);
        moto.acelerar();
    }
}
