package src.Exercicio_5;

import java.util.ArrayList;
import java.util.List;

public class TesteFormas {
    public static void main(String[] args) {
        List<FormaGeometrica> formas = new ArrayList<>();
        formas.add(new Circulo(3));
        formas.add(new Quadrado(4));
        formas.add(new Retangulo(3, 5));
        formas.add(new Triangulo(3, 4, 5));

        for (FormaGeometrica forma : formas) {
            System.out.println("Forma: " + forma.getClass().getSimpleName());
            System.out.printf("Área: %.2f\n", forma.calcularArea());
            System.out.printf("Perímetro: %.2f\n", forma.calcularPerimetro());
            System.out.println();
        }
    }
}
