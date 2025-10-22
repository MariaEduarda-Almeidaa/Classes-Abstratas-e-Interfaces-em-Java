package src.Exercicio_4;

public class SmartTV implements Conectavel, Controlavel {
    private boolean conectado;
    private boolean ligado;
    private String nome;

    public SmartTV(String nome) {
        this.nome = nome;
        this.conectado = false;
        this.ligado = false;
    }

    @Override
    public void conectar() {
        this.conectado = true;
        System.out.println(nome + " Conectada ao Wi-Fi ");
    }

    @Override
    public void ligar() {
        if (conectado) {
            this.ligado = true;
            System.out.println(nome + " Ligada ");
        } else {
            System.out.println("Erro: " + nome + " não está conectada. Não é possível ligar.");
        }
    }

    @Override
    public void desligar() {
        if (ligado) {
            this.ligado = false;
            System.out.println(nome + " Desligada ");
        }
    }

    public boolean isLigado() {
        return ligado;
    }

    public boolean isConectado() {
        return conectado;
    }
}