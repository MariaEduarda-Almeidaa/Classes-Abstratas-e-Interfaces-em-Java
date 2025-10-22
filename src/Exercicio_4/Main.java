package src.Exercicio_4;

public class Main {
    public static void main(String[] args) {
        
        AutomacaoResidencial automacao = new AutomacaoResidencial();

        
        SmartTV tvSala = new SmartTV("TV da Sala");
        SmartTV tvQuarto = new SmartTV("TV do Quarto");

        
        automacao.adicionarDispositivo(tvSala);
        automacao.adicionarDispositivo(tvQuarto);

        System.out.println("=== Iniciando automação residencial ===");
        
        
        System.out.println("\nTentando ligar dispositivos sem conexão:");
        automacao.ligarTodos();

        
        System.out.println("\nConectando todos os dispositivos:");
        automacao.conectarTodos();

        
        System.out.println("\nLigando todos os dispositivos:");
        automacao.ligarTodos();

        
        System.out.println("\nDesligando todos os dispositivos:");
        automacao.desligarTodos();
    }
}