package src.Exercicio_3;

public class Estagiario extends Funcionario {
    public Estagiario(String nome, double salario) {
        super(nome, salario);
    }

    @Override
    public void trabalhar() {
        System.out.println(getNome() + " está auxiliando nas tarefas diárias.");
    }

    @Override
    public double calcularBonificacao() {
        return Math.max(50.0, getSalario() * 0.05);
    }
}
