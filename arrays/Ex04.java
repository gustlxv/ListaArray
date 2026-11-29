package flamingo.aprendendo.arrays;

import java.util.Scanner;

public class Ex04 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double[] notas = new double[4];
        for (int i = 0; i < notas.length; i++) {
            System.out.println("Digite o valor " + (i + 1) + ":");
            notas[i] = scanner.nextDouble();
        }

        double soma = 0;
        for (int i = 0; i < notas.length; i++) {
            soma += notas[i];
        }
        System.out.println("Média: " + soma / notas.length);
    }
}
