package src.Exercicio_2;

public class Carro implements Veiculo {

    private String modelo;
    private double velocidadeAtual;
    private double nivelCombustivel; 

    public Carro(String modelo, double nivelCombustivel) {
        this.modelo = modelo;
        this.nivelCombustivel = nivelCombustivel;
        this.velocidadeAtual = 0.0;
    }

    public String getModelo() {
        return modelo;
    }

    public double getVelocidadeAtual() {
        return velocidadeAtual;
    }

    public double getNivelCombustivel() {
        return nivelCombustivel;
    }

    @Override
    public void acelerar() {
        if (nivelCombustivel <= 0) {
            System.out.println(modelo + " sem combustível! Não pode acelerar.");
            return;
        }
        velocidadeAtual += 10;
        nivelCombustivel -= 0.5;
        if (nivelCombustivel < 0) nivelCombustivel = 0;
        System.out.println(modelo + " acelerou para " + velocidadeAtual + " km/h. Combustível: " + nivelCombustivel + " L");
    }

    @Override
    public void frear() {
        velocidadeAtual -= 10;
        if (velocidadeAtual < 0) velocidadeAtual = 0;
        System.out.println(modelo + " freou. Velocidade agora: " + velocidadeAtual + " km/h");
    }

    @Override
    public void abastecer(double litros) {
        if (litros <= 0) {
            System.out.println("Quantidade inválida para abastecer.");
            return;
        }
        nivelCombustivel += litros;
        System.out.println(modelo + " abastecido com " + litros + " L. Nível agora: " + nivelCombustivel + " L");
    }
}
