package src.Exercicio_3;

public abstract class Funcionario implements Trabalhavel {
    private String nome;
    private double salario;

    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    public String getNome() {
        return nome;
    }

    public double getSalario() {
        return salario;
    }
    
    public abstract double calcularBonificacao();
}
