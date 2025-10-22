package src.Execicio_1;

public class Main {
    public static void main(String[] args) {
        Cachorro dog = new Cachorro("Caramelo", 2);
        Gato cat = new Gato("Banguela", 4);

        System.out.println("Testando o cachorro " + dog.getNome() + ":");
        dog.emitirSom();
        dog.dormir();

        System.out.println("\nTestando o gato " + cat.getNome() + ":");
        cat.emitirSom();
        cat.dormir();
    }
}