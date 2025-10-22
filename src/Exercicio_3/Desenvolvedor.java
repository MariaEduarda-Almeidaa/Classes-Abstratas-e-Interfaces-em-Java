package src.Exercicio_3;

public class Desenvolvedor extends Funcionario {
    public Desenvolvedor(String nome, double salario) {
        super(nome, salario);
    }

    @Override
    public void trabalhar() {
        System.out.println(getNome() + " está desenvolvendo código.");
    }

    @Override
    public double calcularBonificacao() {
        return getSalario() * 0.10;
    }
}
