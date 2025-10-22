package src.Exercicio_3;

public class Main {
    public static void main(String[] args) {
        Funcionario[] funcionarios = new Funcionario[] {
            new Desenvolvedor("Ana", 5000.0),
            new Gerente("Bruno", 9000.0),
            new Estagiario("Carla", 1200.0),
            new Desenvolvedor("Diego", 4500.0),
            new Estagiario("Eduardo", 800.0)
        };

        double totalBonificacoes = 0.0;

        System.out.println("=== Simulação de Trabalho e Bonificações ===\n");

        for (Funcionario f : funcionarios) {
            f.trabalhar();
            double bon = f.calcularBonificacao();
            System.out.printf("%s - Salário: R$ %.2f - Bonificação: R$ %.2f\n", f.getNome(), f.getSalario(), bon);
            totalBonificacoes += bon;
        }

        System.out.printf("\nTotal pago em bonificações: R$ %.2f\n", totalBonificacoes);
    }
}
